package com.mertozcelik.kitapligimcompose.ekranlar

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.mertozcelik.kitapligimcompose.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EkleEkrani(
    turler: List<String>,
    onGeriTiklandi: () -> Unit,
    onKaydet: (ad: String, yazar: String, tur: String, sayfaSayisi: Int) -> Unit
) {
    val secenekTurler = if (turler.isEmpty()) {
        listOf("Roman", "Bilim Kurgu", "Tarih")
    } else {
        turler
    }

    var ad by rememberSaveable { mutableStateOf("") }
    var yazar by rememberSaveable { mutableStateOf("") }
    var sayfaMetni by rememberSaveable { mutableStateOf("") }
    var seciliTur by rememberSaveable { mutableStateOf(secenekTurler.first()) }
    var sayfaHatasi by rememberSaveable { mutableStateOf(false) }

    val kaydetAktif = ad.isNotBlank() && yazar.isNotBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.kitap_ekle)) },
                navigationIcon = {
                    OutlinedButton(
                        onClick = onGeriTiklandi,
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text(text = stringResource(R.string.geri))
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = ad,
                onValueChange = { ad = it },
                label = { Text(text = stringResource(R.string.kitap_adi_etiket)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = yazar,
                onValueChange = { yazar = it },
                label = { Text(text = stringResource(R.string.yazar_etiket)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = sayfaMetni,
                onValueChange = {
                    sayfaMetni = it
                    sayfaHatasi = false
                },
                label = { Text(text = stringResource(R.string.sayfa_sayisi_etiket)) },
                singleLine = true,
                isError = sayfaHatasi,
                supportingText = if (sayfaHatasi) {
                    {
                        Text(
                            text = stringResource(R.string.sayfa_sayisi_hatasi),
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                } else {
                    null
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = stringResource(R.string.tur_sec_etiket),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onBackground
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                secenekTurler.forEach { tur ->
                    FilterChip(
                        selected = seciliTur == tur,
                        onClick = { seciliTur = tur },
                        label = { Text(text = tur) }
                    )
                }
            }

            Button(
                onClick = {
                    val sayfa = sayfaMetni.trim().toIntOrNull()
                    if (sayfa == null || sayfa !in 1..5000) {
                        sayfaHatasi = true
                    } else {
                        onKaydet(ad, yazar, seciliTur, sayfa)
                    }
                },
                enabled = kaydetAktif,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = stringResource(R.string.kaydet))
            }
        }
    }
}