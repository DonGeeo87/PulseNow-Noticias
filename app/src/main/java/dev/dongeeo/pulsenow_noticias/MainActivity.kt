package com.example.pulsenow

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pulsenow.ui.news.NewsActivity
import android.content.Intent

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(Intent(this, NewsActivity::class.java))
        finish()
    }
}