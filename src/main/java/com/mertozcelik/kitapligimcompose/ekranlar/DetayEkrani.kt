package com.mertozcelik.kitapligimcompose.ekranlar

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.mertozcelik.kitapligimcompose.Kitap
import com.mertozcelik.kitapligimcompose.R
import com.mertozcelik.kitapligimcompose.bilesenler.PuanSecici

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetayEkrani(
    kitap: Kitap?,
    onGeriTiklandi: () -> Unit,
    onSayfaGuncelle: (Int) -> Boolean,
    onPuanVer: (Int) -> Unit,
    onSil: () -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.detay_baslik)) },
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
        if (kitap == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = stringResource(R.string.kitap_bulunamadi),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
            return@Scaffold
        }

        var sayfaMetni by rememberSaveable(kitap.id) {
            mutableStateOf(kitap.okunanSayfa.toString())
        }
        var sayfaHatasi by rememberSaveable(kitap.id) {
            mutableStateOf(false)
        }

        val yuzde = if (kitap.sayfaSayisi > 0) {
            (kitap.okunanSayfa * 100) / kitap.sayfaSayisi
        } else {
            0
        }

        val durumMesaji = when {
            kitap.okunanSayfa == 0 -> stringResource(R.string.durum_baslamamis)
            kitap.okunduMu -> stringResource(R.string.durum_bitti)
            yuzde >= 50 -> stringResource(R.string.durum_yari)
            else -> stringResource(R.string.durum_az)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = kitap.ad,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = stringResource(R.string.yazar_format, kitap.yazar),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = stringResource(R.string.tur_format, kitap.tur),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stringResource(
                    R.string.sayfa_durumu,
                    kitap.okunanSayfa,
                    kitap.sayfaSayisi,
                    yuzde
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = durumMesaji,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = sayfaMetni,
                    onValueChange = { yeni ->
                        sayfaMetni = yeni
                        sayfaHatasi = false
                    },
                    label = { Text(text = stringResource(R.string.okunan_sayfa_etiket)) },
                    singleLine = true,
                    isError = sayfaHatasi,
                    supportingText = if (sayfaHatasi) {
                        {
                            Text(
                                text = stringResource(R.string.sayfa_aralik_hatasi, kitap.sayfaSayisi),
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    } else {
                        null
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                Button(
                    onClick = {
                        val deger = sayfaMetni.trim().toIntOrNull()
                        if (deger == null || deger < 0 || deger > kitap.sayfaSayisi) {
                            sayfaHatasi = true
                        } else {
                            val basarili = onSayfaGuncelle(deger)
                            sayfaHatasi = !basarili
                        }
                    }
                ) {
                    Text(text = stringResource(R.string.guncelle))
                }
            }

            PuanSecici(
                seciliPuan = kitap.puan,
                etkin = kitap.okunduMu,
                onPuanSecildi = onPuanVer
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        val paylasMetni = context.getString(
                            R.string.paylas_metni,
                            kitap.ad,
                            kitap.yazar
                        )
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, paylasMetni)
                        }
                        val chooserTitle = context.getString(R.string.paylas)
                        context.startActivity(Intent.createChooser(intent, chooserTitle))
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = stringResource(R.string.paylas))
                }
                Button(
                    onClick = onSil,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = stringResource(R.string.sil))
                }
            }
        }
    }
}