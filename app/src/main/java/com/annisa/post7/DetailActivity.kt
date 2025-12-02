package com.annisa.post7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.annisa.post7.databinding.ActivityDetailBinding
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val releaseDate = intent.getStringExtra("release")
        val description = intent.getStringExtra("desc")
        val originalTitle = intent.getStringExtra("original")
        val cover = intent.getStringExtra("cover")
        val pages = intent.getIntExtra("pages", 0)

        binding.txtDetailTitle.text = title
        binding.txtDetailRelease.text = releaseDate
        binding.txtDetailDesc.text = description
        binding.txtDetailOriginal.text = originalTitle
        binding.txtDetailPages.text = "Pages: $pages"

        Glide.with(this)
            .load(cover)
            .into(binding.imgDetailCover)
    }
}