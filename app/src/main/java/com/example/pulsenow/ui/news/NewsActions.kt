package com.example.pulsenow.ui.news

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.browser.customtabs.CustomTabsIntent
import com.example.pulsenow.R
import com.example.pulsenow.data.model.Article

fun launchCustomTab(context: Context, url: String?) {
    val targetUrl = url ?: run {
        Toast.makeText(context, R.string.missing_url, Toast.LENGTH_SHORT).show()
        return
    }
    try {
        val customTabsIntent = CustomTabsIntent.Builder()
            .setShowTitle(true)
            .build()
        customTabsIntent.launchUrl(context, Uri.parse(targetUrl))
    } catch (_: Exception) {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(targetUrl)))
    }
}

fun shareArticle(context: Context, article: Article) {
    val url = article.url ?: run {
        Toast.makeText(context, R.string.missing_url, Toast.LENGTH_SHORT).show()
        return
    }
    val message = context.getString(R.string.share_message, url)
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }
    context.startActivity(
        Intent.createChooser(intent, context.getString(R.string.share_news))
    )
}

