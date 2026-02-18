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
import androidx.compose.ui.text.style.LineHeightStyle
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
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(
                    id =R.drawable.unam
                ),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 0.1.dp, start = 8.dp)
                    .size(50.dp)
            )

            Image(
                painter = painterResource(
                    id =R.drawable.fi
                ),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 0.1.dp, end = 8.dp)
                    .size(55.dp)
                )

            //Alt + Enter para agregar bibliotecas manualmente
            //Esta es una funcion para mostrar imagenes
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
            }

            Image(
                painter = painterResource(
                    id = R.drawable.android
                ),
                contentDescription = null,
                alpha = 0.25F,
                modifier = modifier
                    .fillMaxWidth()
            )
            Text(
                text = name,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = modifier
                    .fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
        Text(
            text = "Ha completado de manera exitosa dos horas de curso",
            fontSize = 12.sp,
            modifier = modifier
                .fillMaxWidth()
                .padding(top = 0.00001.dp),
            textAlign = TextAlign.Center
        )
        Text(
            text = "Android",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 0.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 70.dp), // separa del "Android"
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            // Firma izquierda
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(id = R.drawable.firma1),
                    contentDescription = null,
                    modifier = Modifier
                        .size(80.dp)
                )
                Text(
                    text = "Alfredo Olivas",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = "Representante",
                    fontSize = 12.sp
                )
            }

            // Firma derecha
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(id = R.drawable.firma2),
                    contentDescription = null,
                    modifier = Modifier
                        .size(80.dp)
                )
                Text(
                    text = "Julion Alvarez",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = "Representante",
                    fontSize = 12.sp
                )
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CrtificatingCourse2026Theme {
        CertificatingCourse(name = "Omar Amado Serapio")
    }
}