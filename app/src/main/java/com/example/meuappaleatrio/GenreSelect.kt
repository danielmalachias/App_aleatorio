package com.example.meuappaleatrio

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.meuappaleatrio.ui.theme.MeuAppAleatórioTheme


@Composable
fun GenreSelectionScreen(onGenreSelected: (String) -> Unit, onNavigateHome: () -> Unit, modifier: Modifier = Modifier) {

    BackHandler {
        onNavigateHome()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF3C3E2D))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color(0xFF4C4E3D))
                .padding(horizontal = 24.dp, vertical = 32.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(id = R.string.selecione_genero),
                color = Color.White,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 44.sp
            )
        }

        Column(
            modifier = Modifier
                .weight(2f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GenreButton(text = stringResource(id = R.string.romance), onClick = { onGenreSelected("Romance") })
            Spacer(modifier = Modifier.height(32.dp))
            GenreButton(text = stringResource(id = R.string.comedia), onClick = { onGenreSelected("Comedy") })
            Spacer(modifier = Modifier.height(32.dp))
            GenreButton(text = stringResource(id = R.string.acao), onClick = { onGenreSelected("Action") })
        }
    }
}

@Composable
fun GenreButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700)),
        shape = RoundedCornerShape(32.dp),
        modifier = modifier
            .width(300.dp)
            .height(64.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
    ) {
        Text(
            text = text,
            color = Color.Black,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GenreSelectPreview() {
    MeuAppAleatórioTheme {
        GenreSelectionScreen(onGenreSelected = {} , onNavigateHome = {})
    }
}