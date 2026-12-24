package com.mertozcelik.kitapligimcompose.bilesenler

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mertozcelik.kitapligimcompose.R
import com.mertozcelik.kitapligimcompose.ui.theme.KitapligimComposeTheme

@Composable
fun PuanSecici(
    seciliPuan: Int?,
    etkin: Boolean,
    onPuanSecildi: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.puan_baslik),
            style = MaterialTheme.typography.titleSmall,
            color = if (etkin) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            }
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(top = 8.dp)
        ) {
            (1..5).forEach { puan ->
                val seciliMi = seciliPuan == puan
                if (seciliMi) {
                    Button(
                        onClick = { onPuanSecildi(puan) },
                        enabled = etkin
                    ) {
                        Text(text = stringResource(R.string.puan_degeri, puan))
                    }
                } else {
                    OutlinedButton(
                        onClick = { onPuanSecildi(puan) },
                        enabled = etkin,
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.onSurface
                        )
                    ) {
                        Text(text = stringResource(R.string.puan_degeri, puan))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PuanSeciciPreview() {
    KitapligimComposeTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            PuanSecici(seciliPuan = 4, etkin = true, onPuanSecildi = {})
            PuanSecici(seciliPuan = null, etkin = false, onPuanSecildi = {})
        }
    }
}