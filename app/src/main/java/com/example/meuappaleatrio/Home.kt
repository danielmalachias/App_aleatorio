package com.example.meuappaleatrio

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.meuappaleatrio.ui.theme.MeuAppAleatórioTheme

sealed class Screen {
    object Start : Screen()
    object GenreSelection : Screen()
    data class MovieDetail(val posterRes: Int, val descriptionRes: Int) : Screen()
}



@Composable
fun MainStartScreen(onStart: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF1B1C14)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(1.5f))
        
        Image(
            painter = painterResource(id = R.drawable.rando),
            contentDescription = "Logo Rando",
            modifier = Modifier.size(220.dp)
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        Button(
            onClick = onStart,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF333526)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .width(240.dp)
                .height(64.dp)
                .padding(bottom = 8.dp)
        ) {
            Text(
                text = stringResource(id = R.string.iniciar),
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }
        
        Spacer(modifier = Modifier.height(48.dp))
    }
}




@Composable
fun MainMovieDetailScreen(posterRes: Int, descriptionRes: Int, onBack: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF3C3E2D))
            .clickable { onBack() }
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.7f),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Image(
                painter = painterResource(id = posterRes),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = stringResource(id = descriptionRes),
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center,
            lineHeight = 30.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainStartScreenPreview() {
    MeuAppAleatórioTheme {
        MainStartScreen(onStart = {})
    }
}



@Preview(showBackground = true)
@Composable
fun MainMovieDetailPreview() {
    MeuAppAleatórioTheme {
        MainMovieDetailScreen(
            posterRes = R.drawable.diario,
            descriptionRes = R.string.desc_diario,
            onBack = {}
        )
    }
}
