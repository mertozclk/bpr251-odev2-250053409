package com.mertozcelik.kitapligimcompose

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class KitapViewModel : ViewModel() {
    val kitaplar = mutableStateListOf<Kitap>().apply {
        addAll(varsayilanKitaplar())
    }

    var seciliTur by mutableStateOf<String?>(null)
        private set

    private var sonrakiId = (kitaplar.maxOfOrNull { it.id } ?: 0) + 1

    fun turSec(tur: String?) {
        seciliTur = tur
    }

    fun kitapBul(id: Int): Kitap? = kitaplar.firstOrNull { it.id == id }

    fun kitapEkle(
        ad: String,
        yazar: String,
        tur: String,
        sayfaSayisi: Int
    ): Kitap {
        val yeniKitap = Kitap(
            id = sonrakiId++,
            ad = ad.trim(),
            yazar = yazar.trim(),
            tur = tur.trim(),
            sayfaSayisi = sayfaSayisi,
            okunanSayfa = 0,
            puan = null
        )
        kitaplar.add(yeniKitap)
        return yeniKitap
    }

    fun okunanSayfaGuncelle(id: Int, yeniSayfa: Int): Boolean {
        val index = kitaplar.indexOfFirst { it.id == id }
        if (index == -1) return false

        val eski = kitaplar[index]
        if (yeniSayfa < 0 || yeniSayfa > eski.sayfaSayisi) return false

        val yeniPuan = if (yeniSayfa < eski.sayfaSayisi) null else eski.puan
        kitaplar[index] = eski.copy(
            okunanSayfa = yeniSayfa,
            puan = yeniPuan
        )
        return true
    }

    fun puanVer(id: Int, puan: Int): Boolean {
        val index = kitaplar.indexOfFirst { it.id == id }
        if (index == -1) return false

        val eski = kitaplar[index]
        if (!eski.okunduMu) return false
        if (puan !in 1..5) return false

        kitaplar[index] = eski.copy(puan = puan)
        return true
    }

    fun kitapSil(id: Int): Boolean {
        val index = kitaplar.indexOfFirst { it.id == id }
        if (index == -1) return false

        kitaplar.removeAt(index)
        return true
    }

    private fun varsayilanKitaplar(): List<Kitap> = listOf(
        Kitap(1, "Suç ve Ceza", "Fyodor Dostoyevski", "Roman", 687, 687, 5),
        Kitap(2, "1984", "George Orwell", "Bilim Kurgu", 328, 328, 4),
        Kitap(3, "Dune", "Frank Herbert", "Bilim Kurgu", 604, 240, null),
        Kitap(4, "Kürk Mantolu Madonna", "Sabahattin Ali", "Roman", 160, 95, null),
        Kitap(5, "Sapiens", "Yuval Noah Harari", "Tarih", 443, 0, null),
        Kitap(6, "Tüfek, Mikrop ve Çelik", "Jared Diamond", "Tarih", 480, 0, null),
        Kitap(7, "Simyacı", "Paulo Coelho", "Roman", 184, 184, 4),
        Kitap(8, "Zaman Makinesi", "H. G. Wells", "Bilim Kurgu", 118, 40, null)
    )
}