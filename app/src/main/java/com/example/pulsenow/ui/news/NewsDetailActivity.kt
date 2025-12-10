package com.example.pulsenow.ui.news

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.pulsenow.R
import com.example.pulsenow.data.model.Article
import com.example.pulsenow.data.model.NewsOrigin
import com.example.pulsenow.ui.news.compose.CategoryChip
import com.example.pulsenow.ui.news.compose.PulseNowTheme
import com.example.pulsenow.ui.news.formatRelativeTime

class NewsDetailActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val args = intent.toDetailArgs()
        setContent {
            PulseNowTheme {
                DetailScreen(
                    args = args,
                    onBack = { finish() },
                    onOpenSource = {
                        launchCustomTab(this, args.url)
                    },
                    onShare = {
                        shareArticle(this, Article(url = args.url))
                    }
                )
            }
        }
    }

    companion object {
        private const val EXTRA_TITLE = "extra_title"
        private const val EXTRA_DESCRIPTION = "extra_description"
        private const val EXTRA_URL = "extra_url"
        private const val EXTRA_IMAGE = "extra_image"
        private const val EXTRA_PUBLISHED = "extra_published"
        private const val EXTRA_AUTHOR = "extra_author"
        private const val EXTRA_ORIGIN = "extra_origin"

        fun createIntent(context: Context, article: Article): Intent =
            Intent(context, NewsDetailActivity::class.java).apply {
                putExtra(EXTRA_TITLE, article.title)
                putExtra(EXTRA_DESCRIPTION, article.description)
                putExtra(EXTRA_URL, article.url)
                putExtra(EXTRA_IMAGE, article.urlToImage)
                putExtra(EXTRA_PUBLISHED, article.publishedAt)
                putExtra(EXTRA_AUTHOR, article.author ?: article.source?.name)
                putExtra(EXTRA_ORIGIN, article.origin.name)
            }
    }

    private fun Intent.toDetailArgs(): DetailArgs = DetailArgs(
        title = getStringExtra(EXTRA_TITLE),
        description = getStringExtra(EXTRA_DESCRIPTION),
        url = getStringExtra(EXTRA_URL),
        imageUrl = getStringExtra(EXTRA_IMAGE),
        publishedAt = getStringExtra(EXTRA_PUBLISHED),
        author = getStringExtra(EXTRA_AUTHOR),
        origin = getStringExtra(EXTRA_ORIGIN)?.let {
            runCatching { NewsOrigin.valueOf(it) }.getOrDefault(NewsOrigin.CHILE)
        } ?: NewsOrigin.CHILE
    )
}

data class DetailArgs(
    val title: String?,
    val description: String?,
    val url: String?,
    val imageUrl: String?,
    val publishedAt: String?,
    val author: String?,
    val origin: NewsOrigin
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DetailScreen(
    args: DetailArgs,
    onBack: () -> Unit,
    onOpenSource: () -> Unit,
    onShare: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = args.title.orEmpty(), maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(args.imageUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = args.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop,
                placeholder = ColorPainter(Color(0xFFE5E5E5)),
                error = ColorPainter(Color(0xFFE5E5E5)),
                fallback = ColorPainter(Color(0xFFE5E5E5))
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CategoryChip(origin = args.origin)
                formatRelativeTime(args.publishedAt)?.let {
                    Text(
                        text = stringResource(R.string.published_ago, it),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 15.sp
                    )
                }
            }

            Text(
                text = args.title.orEmpty(),
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )
            )

            args.author?.takeIf { it.isNotBlank() }?.let { author ->
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.article_author, author),
                        modifier = Modifier.padding(12.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 15.sp
                    )
                }
            }

            Text(
                text = args.description ?: stringResource(id = R.string.missing_description),
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 16.sp),
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = onOpenSource,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Text(text = stringResource(id = R.string.open_in_source))
                }

                OutlinedButton(
                    onClick = onShare,
                    modifier = Modifier.weight(1f),
                    border = BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.primary
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(text = stringResource(id = R.string.share_news))
                }
            }
        }
    }
}

