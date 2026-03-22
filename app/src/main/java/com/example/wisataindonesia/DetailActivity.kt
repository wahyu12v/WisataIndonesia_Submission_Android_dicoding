package com.example.wisataindonesia

import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    private var namaWisata = ""
    private var lokasiWisata = ""
    private var deskripsiWisata = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setBackgroundDrawable(
            android.graphics.drawable.ColorDrawable(
                android.graphics.Color.parseColor("#1565C0")
            )
        )

        namaWisata = intent.getStringExtra("NAMA") ?: ""
        lokasiWisata = intent.getStringExtra("LOKASI") ?: ""
        deskripsiWisata = intent.getStringExtra("DESKRIPSI") ?: ""
        val gambar = intent.getIntExtra("GAMBAR", 0)

        supportActionBar?.title = ""

        // Decode gambar dengan ukuran kecil agar tidak crash
        try {
            val options = BitmapFactory.Options().apply {
                inJustDecodeBounds = true
            }
            BitmapFactory.decodeResource(resources, gambar, options)
            options.inSampleSize = calculateInSampleSize(options, 800, 600)
            options.inJustDecodeBounds = false
            val bitmap = BitmapFactory.decodeResource(resources, gambar, options)
            findViewById<ImageView>(R.id.imgDetail).setImageBitmap(bitmap)
        } catch (e: Exception) {
            findViewById<ImageView>(R.id.imgDetail).setImageResource(gambar)
        }

        findViewById<TextView>(R.id.tvNamaDetail).text = namaWisata
        findViewById<TextView>(R.id.tvLokasiDetail).text = lokasiWisata
        findViewById<TextView>(R.id.tvLokasiInfo).text = lokasiWisata
        findViewById<TextView>(R.id.tvDeskripsiDetail).text = deskripsiWisata
    }

    private fun calculateInSampleSize(options: BitmapFactory.Options, reqWidth: Int, reqHeight: Int): Int {
        val height = options.outHeight
        val width = options.outWidth
        var inSampleSize = 1
        if (height > reqHeight || width > reqWidth) {
            val halfHeight = height / 2
            val halfWidth = width / 2
            while ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth) {
                inSampleSize *= 2
            }
        }
        return inSampleSize
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_detail, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> { finish(); true }
            R.id.action_share -> {
                val shareIntent = Intent(Intent.ACTION_SEND)
                shareIntent.type = "text/plain"
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, namaWisata)
                shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Yuk kunjungi $namaWisata di $lokasiWisata!\n\n$deskripsiWisata"
                )
                startActivity(Intent.createChooser(shareIntent, "Bagikan via"))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}