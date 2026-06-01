package com.example.meuappaleatrio

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Start) }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color(0xFF1B1C14)
    ) {
        when (val screen = currentScreen) {
            is Screen.Start -> MainStartScreen(onStart = { currentScreen = Screen.GenreSelection })
            is Screen.GenreSelection -> GenreSelectionScreen(
                onGenreSelected = { genre ->
                    currentScreen = when (genre) {
                        "Romance" -> listOf(
                            Screen.MovieDetail(R.drawable.diario, R.string.desc_diario),
                            Screen.MovieDetail(R.drawable.simplesmente_acontece, R.string.desc_simplesmente)
                        ).random()
                        "Comedy" -> listOf(
                            Screen.MovieDetail(R.drawable.gente_grande, R.string.desc_gente_grande),
                        Screen.MovieDetail(R.drawable.as_mil_palavras, R.string.mil)
                            ).random()
                            "Action" -> listOf(Screen.MovieDetail(R.drawable.superman, R.string.desc_superman),
                            Screen.MovieDetail(posterRes = R.drawable.spider_man_into, R.string.desc_spiderman)
                            ).random()

                        else -> Screen.Start
                    } as Screen
                },
                onNavigateHome = { currentScreen = Screen.Start }
            )
            is Screen.MovieDetail -> MainMovieDetailScreen(
                posterRes = screen.posterRes,
                descriptionRes = screen.descriptionRes,
                onBack = { currentScreen = Screen.GenreSelection }
            )
        }
    }
}