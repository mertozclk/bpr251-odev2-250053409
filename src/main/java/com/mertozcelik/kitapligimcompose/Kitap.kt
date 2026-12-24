package com.mertozcelik.kitapligimcompose

data class Kitap(
    val id: Int,
    val ad: String,
    val yazar: String,
    val tur: String,
    val sayfaSayisi: Int,
    val okunanSayfa: Int = 0,
    val puan: Int? = null
) {
    val okunduMu: Boolean
        get() = sayfaSayisi > 0 && okunanSayfa == sayfaSayisi
}