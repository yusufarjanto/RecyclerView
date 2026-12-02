package com.yudev.recyclerview

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Menghubungkan komponen dengan layout XML
        val imgDetail = findViewById<ImageView>(R.id.img_detail)
        val tvName = findViewById<TextView>(R.id.tv_detail_name)
        val tvDescription = findViewById<TextView>(
            R.id.tv_detail_description
        )

        // Mengambil nama dan deskripsi
        val name = intent.getStringExtra("EXTRA_NAME")
        val description = intent.getStringExtra("EXTRA_DESCRIPTION")

        // Mengambil foto
        val photo = intent.getIntExtra("EXTRA_PHOTO", 0)

        // Menampilkan data ke halaman detail
        tvName.text = name
        tvDescription.text = description
        imgDetail.setImageResource(photo)
    }
}