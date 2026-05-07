package com.example.yemeksiparisi

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MenuActivity : AppCompatActivity() {

    private var toplamTutar = 0.0
    private lateinit var tvSepetTutar: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        // 1. GİRİŞ YAPAN KULLANICIYI OKUMA VE SELAMLAMA
        val tvHosgeldin: TextView = findViewById(R.id.tvHosgeldin)
        val ayarlar = getSharedPreferences("KullaniciBilgileri", Context.MODE_PRIVATE)
        val kullaniciAdi = ayarlar.getString("isim", "Müşteri")
        tvHosgeldin.text = "Hoş Geldin, $kullaniciAdi! Karnın aç mı?"

        // 2. BİLEŞENLERİ TANIMLAMA
        tvSepetTutar = findViewById(R.id.tvSepetTutar)
        val btnSiparisVer: Button = findViewById(R.id.btnSiparisVer)
        val btnCikisYap: Button = findViewById(R.id.btnCikisYap)
        val btnSepetiTemizle: Button = findViewById(R.id.btnSepetiTemizle)
        val rvYemekler: RecyclerView = findViewById(R.id.rvYemekler)

        rvYemekler.layoutManager = LinearLayoutManager(this)

        // 3. YEMEK LİSTESİ
        val menumuz = listOf(
            Yemek("Karışık Pizza", 180.0, R.drawable.pizza),
            Yemek("Gurme Burger", 150.0, R.drawable.burger),
            Yemek("Adana Kebap", 220.0, R.drawable.kebap),
            Yemek("Patates Kızartması", 60.0, R.drawable.patates),
            Yemek("Kola", 35.0, R.drawable.kola),
            Yemek("Sütlaç", 80.0, R.drawable.sutlac),
            Yemek("Şinitsel", 140.0, R.drawable.sinitsel),
            Yemek("Tantuni Dürüm", 270.0, R.drawable.tantuni) // Bu VIP görünecek (270 > 200)
        )

        // 4. ADAPTÖRÜ BAĞLAMA VE LAMBDA
        val adapter = YemekAdapter(menumuz) { secilenYemek ->
            toplamTutar += secilenYemek.fiyat
            tvSepetTutar.text = "Toplam: $toplamTutar TL"
            Toast.makeText(this, "${secilenYemek.ad} sepete eklendi!", Toast.LENGTH_SHORT).show()
        }
        rvYemekler.adapter = adapter

        // 5. GÖREV 2: ÇIKIŞ YAP BUTONU
        btnCikisYap.setOnClickListener {
            ayarlar.edit().remove("isim").apply()
            Toast.makeText(this, "Başarıyla çıkış yapıldı", Toast.LENGTH_SHORT).show()
            finish()
        }

        // 6. GÖREV 4: SEPETİ TEMİZLE BUTONU
        btnSepetiTemizle.setOnClickListener {
            if (toplamTutar > 0) {
                toplamTutar = 0.0
                tvSepetTutar.text = "Toplam: 0.0 TL"
                Toast.makeText(this, "Sepet temizlendi!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Sepetiniz zaten boş!", Toast.LENGTH_SHORT).show()
            }
        }

        // 7. GÖREV 3 & 5: SİPARİŞ VER BUTONU
        btnSiparisVer.setOnClickListener {
            if (toplamTutar == 0.0) {
                Toast.makeText(this, "Önce sepete yemek eklemelisin!", Toast.LENGTH_SHORT).show()
            }
            else if (toplamTutar < 100.0) {
                val eksikTutar = 100.0 - toplamTutar
                Toast.makeText(this, "Minimum sipariş tutarı 100 TL'dir. Eksik: $eksikTutar TL", Toast.LENGTH_LONG).show()
            }
            else {
                // Başarılı Sipariş
                Toast.makeText(this, "Sipariş alındı! Tutar: $toplamTutar TL", Toast.LENGTH_LONG).show()

                // GÖREV 5: Son siparişi hafızaya kaydet (SharedPreferences)
                ayarlar.edit().putFloat("SonSiparisTutari", toplamTutar.toFloat()).apply()

                // Sepeti sıfırla
                toplamTutar = 0.0
                tvSepetTutar.text = "Toplam: 0.0 TL"
            }
        }
    }
}