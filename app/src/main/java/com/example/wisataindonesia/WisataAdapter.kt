package com.example.wisataindonesia

import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WisataAdapter(
    private val listWisata: List<Wisata>,
    private val onItemClick: (Wisata) -> Unit
) : RecyclerView.Adapter<WisataAdapter.WisataViewHolder>() {

    inner class WisataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgWisata: ImageView = itemView.findViewById(R.id.imgWisata)
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvLokasi: TextView = itemView.findViewById(R.id.tvLokasi)
        val tvDeskripsiSingkat: TextView = itemView.findViewById(R.id.tvDeskripsiSingkat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WisataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wisata, parent, false)
        return WisataViewHolder(view)
    }

    override fun onBindViewHolder(holder: WisataViewHolder, position: Int) {
        val wisata = listWisata[position]

        val options = BitmapFactory.Options().apply {
            inSampleSize = 4
        }
        val bitmap = BitmapFactory.decodeResource(
            holder.itemView.context.resources,
            wisata.gambar,
            options
        )
        holder.imgWisata.setImageBitmap(bitmap)
        holder.tvNama.text = wisata.nama
        holder.tvLokasi.text = wisata.lokasi
        holder.tvDeskripsiSingkat.text = wisata.deskripsiSingkat
        holder.itemView.setOnClickListener { onItemClick(wisata) }
    }

    override fun getItemCount(): Int = listWisata.size
}