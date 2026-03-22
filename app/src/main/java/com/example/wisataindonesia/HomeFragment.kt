package com.example.wisataindonesia

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val rvWisata = view.findViewById<RecyclerView>(R.id.rvWisata)
        rvWisata.layoutManager = LinearLayoutManager(requireContext())
        rvWisata.adapter = WisataAdapter(DataWisata.daftarWisata) { wisata ->
            val intent = Intent(requireContext(), DetailActivity::class.java)
            intent.putExtra("NAMA", wisata.nama)
            intent.putExtra("LOKASI", wisata.lokasi)
            intent.putExtra("DESKRIPSI", wisata.deskripsiLengkap)
            intent.putExtra("GAMBAR", wisata.gambar)
            startActivity(intent)
        }
    }
}