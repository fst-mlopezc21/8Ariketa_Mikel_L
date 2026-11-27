package com.example.a8ariketa

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a8ariketa.models.Datuak
import com.example.a8ariketa.models.Txakurra
import com.example.a8ariketa.ui.theme._8AriketaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _8AriketaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TxakurrakAPP(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun TxakurrakAPP(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val datuak = remember { Datuak().datuakLortu(context) }

    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(datuak) { txakurra ->
            TxakurraItem(txakurra = txakurra)
        }
    }
}

@Composable
fun TxakurraItem(txakurra: Txakurra, modifier: Modifier = Modifier) {
    Card(modifier.fillMaxWidth().padding(10.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TxakurraIcon(txakurra = txakurra)
            TxakurraInformazioa(
                txakurra = txakurra,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
    }
}

@Composable
fun TxakurraIcon(txakurra: Txakurra, modifier: Modifier = Modifier) {
    val ikonoa = when (txakurra.irudia) {
        "argia" -> R.drawable.argia
        "beltza" -> R.drawable.beltza
        "haizea" -> R.drawable.haizea
        "izar" -> R.drawable.izar
        "lagun" -> R.drawable.lagun
        "lur" -> R.drawable.lur
        "mendia" -> R.drawable.mendia
        "sua" -> R.drawable.sua
        "txiki" -> R.drawable.txiki
        else -> R.drawable.argia
    }

    Image(
        painter = painterResource(id = ikonoa),
        contentDescription = txakurra.izena,
        modifier = modifier
            .size(64.dp)
    )
}

@Composable
fun TxakurraInformazioa(txakurra: Txakurra, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = txakurra.izena
        )
        Text(
            text = "${txakurra.adina} urte"
        )
        Text(
            text = txakurra.deskribapena
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TxakurraPreview() {
    _8AriketaTheme {
        TxakurrakAPP()
    }
}
