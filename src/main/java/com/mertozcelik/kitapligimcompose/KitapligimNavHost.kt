package com.mertozcelik.kitapligimcompose

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.mertozcelik.kitapligimcompose.ekranlar.DetayEkrani
import com.mertozcelik.kitapligimcompose.ekranlar.EkleEkrani
import com.mertozcelik.kitapligimcompose.ekranlar.ListeEkrani

@Composable
fun KitapligimNavHost(
    viewModel: KitapViewModel,
    kimlikSatiri: String
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ListeRota
    ) {
        composable<ListeRota> {
            ListeEkrani(
                kitaplar = viewModel.kitaplar,
                seciliTur = viewModel.seciliTur,
                onTurSecildi = { viewModel.turSec(it) },
                onKitapSecildi = { kitapId ->
                    navController.navigate(DetayRota(kitapId = kitapId))
                },
                onKitapEkleTiklandi = {
                    navController.navigate(EkleRota)
                },
                kimlikSatiri = kimlikSatiri
            )
        }

        composable<DetayRota> { backStackEntry ->
            val rota: DetayRota = backStackEntry.toRoute()
            val kitap = viewModel.kitapBul(rota.kitapId)

            DetayEkrani(
                kitap = kitap,
                onGeriTiklandi = {
                    navController.popBackStack()
                },
                onSayfaGuncelle = { yeniSayfa ->
                    viewModel.okunanSayfaGuncelle(rota.kitapId, yeniSayfa)
                },
                onPuanVer = { puan ->
                    viewModel.puanVer(rota.kitapId, puan)
                },
                onSil = {
                    viewModel.kitapSil(rota.kitapId)
                    navController.popBackStack<ListeRota>(inclusive = false)
                }
            )
        }

        composable<EkleRota> {
            val turler = viewModel.kitaplar.map { it.tur }.distinct().sorted()

            EkleEkrani(
                turler = turler,
                onGeriTiklandi = {
                    navController.popBackStack()
                },
                onKaydet = { ad, yazar, tur, sayfaSayisi ->
                    val eklenen = viewModel.kitapEkle(ad, yazar, tur, sayfaSayisi)
                    navController.navigate(DetayRota(kitapId = eklenen.id)) {
                        popUpTo<ListeRota> {
                            inclusive = false
                        }
                    }
                }
            )
        }
    }
}