package com.example.yemeksiparisi

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etKullaniciAdi: EditText = findViewById(R.id.etKullaniciAdi)
        val btnGiris: Button = findViewById(R.id.btnGiris)

        // GÖREV 5: Son sipariş tutarını gösterecek TextView
        // (XML'de bu ID ile bir TextView eklediğinden emin ol)
        val tvSonSiparis: TextView = findViewById(R.id.tvSonSiparis)

        // SharedPreferences ile "otomatik giriş" kontrolü
        val ayarlar = getSharedPreferences("KullaniciBilgileri", Context.MODE_PRIVATE)
        val kayitliIsim = ayarlar.getString("isim", "")

        // GÖREV 5: Son sipariş tutarını oku ve ekrana yaz
        val sonTutar = ayarlar.getFloat("SonSiparisTutari", 0.0f)
        if (sonTutar > 0) {
            tvSonSiparis.text = "Son siparişiniz: $sonTutar TL"
        } else {
            tvSonSiparis.text = "Henüz siparişiniz yok."
        }

        // Eğer isim zaten kayıtlıysa, adını kutuya otomatik yaz!
        if (kayitliIsim != "") {
            etKullaniciAdi.setText(kayitliIsim)
            Toast.makeText(this, "Tekrar Hoş Geldin $kayitliIsim!", Toast.LENGTH_SHORT).show()
        }

        btnGiris.setOnClickListener {
            val girilenIsim = etKullaniciAdi.text.toString()

            if (girilenIsim.isNotEmpty()) {
                // İsmi hafızaya kaydet
                ayarlar.edit().putString("isim", girilenIsim).apply()

                // Menü ekranına geçiş yap
                val niyet = Intent(this, MenuActivity::class.java)
                startActivity(niyet)
            } else {
                Toast.makeText(this, "Lütfen bir isim girin!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}