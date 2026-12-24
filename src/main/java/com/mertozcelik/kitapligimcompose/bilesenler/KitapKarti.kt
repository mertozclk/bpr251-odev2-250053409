package com.mertozcelik.kitapligimcompose.bilesenler

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mertozcelik.kitapligimcompose.Kitap
import com.mertozcelik.kitapligimcompose.R
import com.mertozcelik.kitapligimcompose.ui.theme.KitapligimComposeTheme

@Composable
fun KitapKarti(
    kitap: Kitap,
    onTiklandi: () -> Unit,
    modifier: Modifier = Modifier
) {
    val yuzde = if (kitap.sayfaSayisi > 0) {
        (kitap.okunanSayfa * 100) / kitap.sayfaSayisi
    } else {
        0
    }

    val durumMetni = when {
        kitap.okunanSayfa == 0 -> stringResource(R.string.henuz_baslanmadi)
        kitap.okunduMu -> {
            val yildiz = kitap.puan?.let { " " + "★".repeat(it) } ?: ""
            stringResource(R.string.okundu) + yildiz
        }
        else -> stringResource(R.string.sayfa_durumu, kitap.okunanSayfa, kitap.sayfaSayisi, yuzde)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onTiklandi),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = kitap.ad,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = kitap.yazar,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = kitap.tur,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = durumMetni,
                style = MaterialTheme.typography.bodySmall,
                color = if (kitap.okunduMu) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun KitapKartiPreview() {
    KitapligimComposeTheme {
        Column(modifier = Modifier.padding(16.dp)) {


            KitapKarti(
                kitap = Kitap(1, "Suç ve Ceza", "Fyodor Dostoyevski", "Roman", 687, 687, 5),
                onTiklandi = {}
            )
            Spacer(modifier = Modifier.height(8.dp))

            KitapKarti(
                kitap = Kitap(2, "Dune", "Frank Herbert", "Bilim Kurgu", 604, 240, null),
                onTiklandi = {}
            )


        }
    }
}