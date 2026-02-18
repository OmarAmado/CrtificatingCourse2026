package com.example.crtificatingcourse2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.crtificatingcourse2026.ui.theme.CrtificatingCourse2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CrtificatingCourse2026Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CertificatingCourse(
                        name = "Omar Amado Serapio",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CertificatingCourse(name: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(30.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Box(
            modifier = Modifier.fillMaxWidth().weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.unam),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .size(50.dp)
            )

            Image(
                painter = painterResource(id = R.drawable.fi),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(55.dp)
            )

            // Logo de Android de fondo
            Image(
                painter = painterResource(id = R.drawable.android),
                contentDescription = null,
                alpha = 0.20F,
                modifier = Modifier.fillMaxWidth()
            )

            Column(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Departamento de Desarrollo",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Este certificado es presentado a:",
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 30.dp)
                )

                // El nombre ahora está dentro de la columna para que aparezca debajo del texto
                Text(
                    text = name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }

        Text(
            text = "Ha completado de manera exitosa dos horas de curso",
            fontSize = 12.sp,
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            textAlign = TextAlign.Center
        )
        Text(
            text = "Android",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            FirmaIndividual("Alfredo Olivas", R.drawable.firma1)
            FirmaIndividual("Julion Alvarez", R.drawable.firma2)
        }
    }
}

@Composable
fun FirmaIndividual(nombre: String, idImagen: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(id = idImagen),
            contentDescription = null,
            modifier = Modifier.size(80.dp)
        )
        Text(text = nombre, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(text = "Representante", fontSize = 12.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CrtificatingCourse2026Theme {
        CertificatingCourse(name = "Omar Amado Serapio")
    }
}
