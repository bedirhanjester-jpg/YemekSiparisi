package com.example.yemeksiparisi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class YemekAdapter(
    private val yemekListesi: List<Yemek>,
    private val sepeteEkleTiklandi: (Yemek) -> Unit
) : RecyclerView.Adapter<YemekAdapter.YemekVH>() {

    class YemekVH(v: View) : RecyclerView.ViewHolder(v) {
        val ivResim: ImageView = v.findViewById(R.id.ivYemekResim)
        val tvAd: TextView = v.findViewById(R.id.tvYemekAd)
        val tvFiyat: TextView = v.findViewById(R.id.tvYemekFiyat)
        val btnEkle: Button = v.findViewById(R.id.btnSepeteEkle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): YemekVH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_yemek, parent, false)
        return YemekVH(view)
    }

    override fun getItemCount(): Int = yemekListesi.size

    override fun onBindViewHolder(holder: YemekVH, position: Int) {
        val anlikYemek = yemekListesi[position]

        // GÖREV 6: Eğer fiyat 200'den büyükse ismine (VIP) ekle
        if (anlikYemek.fiyat > 200) {
            holder.tvAd.text = "${anlikYemek.ad} (VIP)"
        } else {
            holder.tvAd.text = anlikYemek.ad
        }

        holder.ivResim.setImageResource(anlikYemek.resimId)
        holder.tvFiyat.text = "${anlikYemek.fiyat} TL"

        holder.btnEkle.setOnClickListener {
            sepeteEkleTiklandi(anlikYemek)
        }
    }
}