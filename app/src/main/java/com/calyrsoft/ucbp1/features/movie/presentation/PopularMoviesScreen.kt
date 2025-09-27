package com.calyrsoft.ucbp1.features.movie.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.calyrsoft.ucbp1.features.movie.data.database.entity.MovieEntity

@Composable
fun PopularMoviesView(
    movies: List<MovieEntity>,
    onLikeClicked: (MovieEntity) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(movies) { movie ->
            MovieItem(
                movie = movie,
                onLikeClicked = { onLikeClicked(movie) }
            )
        }
    }
}

@Composable
fun MovieItem(
    movie: MovieEntity,
    onLikeClicked: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = movie.title, style = MaterialTheme.typography.titleMedium)
            Text(text = movie.description ?: "", style = MaterialTheme.typography.bodyMedium)
        }
        IconButton(onClick = onLikeClicked) {
            Icon(
                imageVector = if (movie.isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = "Like"
            )
        }
    }
}
