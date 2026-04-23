package com.example.a2417051022_khailanoverisyanurdi_utp_tam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a2417051022_khailanoverisyanurdi_utp_tam.ui.theme._2417051022_KhailaNoverisyaNurdi_UTP_TAMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _2417051022_KhailaNoverisyaNurdi_UTP_TAMTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Selamat Datang $name!",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        modifier = modifier
    )

    Image(
        painter = painterResource(id= R.drawable.bg),
        contentDescription = "Background imageage",
        modifier = modifier.padding(40.dp)

    )



}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    _2417051022_KhailaNoverisyaNurdi_UTP_TAMTheme {
        Greeting("Rusdi!")
    }
}