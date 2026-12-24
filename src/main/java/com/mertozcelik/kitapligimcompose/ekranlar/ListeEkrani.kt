package com.mertozcelik.kitapligimcompose.ekranlar

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mertozcelik.kitapligimcompose.Kitap
import com.mertozcelik.kitapligimcompose.R
import com.mertozcelik.kitapligimcompose.bilesenler.KitapKarti

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListeEkrani(
    kitaplar: List<Kitap>,
    seciliTur: String?,
    onTurSecildi: (String?) -> Unit,
    onKitapSecildi: (Int) -> Unit,
    onKitapEkleTiklandi: () -> Unit,
    kimlikSatiri: String
) {
    val turler = kitaplar.map { it.tur }.distinct().sorted()
    val gosterilenKitaplar = if (seciliTur == null) {
        kitaplar
    } else {
        kitaplar.filter { it.tur == seciliTur }
    }

    val okunduSayisi = gosterilenKitaplar.count { it.okunduMu }
    val toplamOkunanSayfa = gosterilenKitaplar.sumOf { it.okunanSayfa }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.app_name)) },
                actions = {
                    Button(
                        onClick = onKitapEkleTiklandi,
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Text(text = stringResource(R.string.kitap_ekle))
                    }
                }
            )
        },
        bottomBar = {
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = kimlikSatiri,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp, horizontal = 12.dp)
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = seciliTur == null,
                    onClick = { onTurSecildi(null) },
                    label = { Text(text = stringResource(R.string.tumu)) }
                )
                turler.forEach { tur ->
                    FilterChip(
                        selected = seciliTur == tur,
                        onClick = { onTurSecildi(tur) },
                        label = { Text(text = tur) }
                    )
                }
            }

            Text(
                text = stringResource(
                    R.string.ozet_satiri,
                    gosterilenKitaplar.size,
                    okunduSayisi,
                    toplamOkunanSayfa
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(4.dp))

            if (gosterilenKitaplar.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.liste_bos),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = gosterilenKitaplar,
                        key = { it.id }
                    ) { kitap ->
                        KitapKarti(
                            kitap = kitap,
                            onTiklandi = { onKitapSecildi(kitap.id) }
                        )
                    }
                }
            }
        }
    }
}