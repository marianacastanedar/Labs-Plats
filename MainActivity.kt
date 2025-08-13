package com.example.laboratorio4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.laboratorio4.ui.theme.Laboratorio4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Laboratorio4Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UvgFondo(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
fun UvgFondo(modifier: Modifier = Modifier) {
    val verdeUVG = Color(0xFF0B5A2B)
    val Seccion3Padding = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp)

    Box(
        modifier = modifier
            .border(10.dp, verdeUVG)
            .padding(16.dp)
    ) {

        Image(
            painter = painterResource(id = R.drawable.logouvg),
            contentDescription = null,
            modifier = Modifier
                .matchParentSize()
                .align(Alignment.Center),
            contentScale = ContentScale.Fit,
            alpha = 0.15f            // mas opaca
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(150.dp)) //margen de arriba

            Text(
                text = "Universidad del Valle\nde Guatemala",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 40.sp,
                //modifier = Modifier.padding(vertical = 16.dp),
            )

            Spacer(Modifier.height(30.dp))

            Text(
                text = "Programación de plataformas\nmóviles, Sección 30",
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                lineHeight = 28.sp
            )

            Spacer(Modifier.height(28.dp))

            Row(modifier = Seccion3Padding) {
                Text(
                    text = "INTEGRANTES",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.End

                ) {
                    Text("Mariana Castañeda", fontSize = 16.sp,)
                    Text("Carlos López", fontSize = 16.sp,)
                    Text("Juan Orozco", fontSize = 16.sp)
                }
            }

            Spacer(Modifier.height(22.dp))

            Row(modifier = Seccion3Padding) {
                Text(
                    text = "CATEDRÁTICO",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "Juan Carlos Durini",
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Right
                )
            }

            Spacer(Modifier.height(40.dp))

            Text(text = "Mariana Castañeda Ramírez", fontSize = 20.sp)
            Text(text = "Carné: 24481", fontSize = 20.sp)


        }
    }
}

@Preview(showBackground = true, showSystemUi = false)
@Composable
fun UvgFondoPreview() {
    Laboratorio4Theme {
        UvgFondo(Modifier.fillMaxSize())
    }
}
