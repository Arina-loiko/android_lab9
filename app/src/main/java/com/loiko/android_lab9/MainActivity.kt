package com.loiko.android_lab9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.loiko.android_lab9.ui.theme.Android_Lab9Theme

data class Movie(
    val title: String,
    val year: Int,
    val genre: String,
    val director: String,
    val description: String,
    val imageRes: Int
)

val movies = listOf(
    Movie(
        title = "Начало",
        year = 2010,
        genre = "Фантастика / Триллер",
        director = "Кристофер Нолан",
        description = "Дом Кобб - вор, который крадёт секреты из подсознания людей во время сна. Ему предлагают шанс вернуться домой - нужно не украсть идею, а внедрить её.",
        imageRes = R.drawable.movie_inception
    ),
    Movie(
        title = "Тёмный рыцарь",
        year = 2008,
        genre = "Боевик / Криминал",
        director = "Кристофер Нолан",
        description = "Бэтмен противостоит Джокеру - преступному гению, который хочет погрузить Готэм в хаос. Один из лучших фильмов о супергероях.",
        imageRes = R.drawable.movie_dark_knight
    ),
    Movie(
        title = "Интерстеллар",
        year = 2014,
        genre = "Фантастика / Драма",
        director = "Кристофер Нолан",
        description = "Земля умирает. Группа астронавтов отправляется через червоточину в поисках новой планеты для человечества.",
        imageRes = R.drawable.movie_interstellar
    ),
    Movie(
        title = "Матрица",
        year = 1999,
        genre = "Фантастика / Боевик",
        director = "Вачовски",
        description = "Хакер Нео узнаёт, что реальность - это симуляция. Он присоединяется к борьбе против машин, управляющих человечеством.",
        imageRes = R.drawable.movie_matrix
    ),
    Movie(
        title = "Леон",
        year = 1994,
        genre = "Боевик / Триллер",
        director = "Люк Бессон",
        description = "Профессиональный киллер берёт под защиту девочку Матильду, семья которой была убита коррумпированными полицейскими.",
        imageRes = R.drawable.movie_leon
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Android_Lab9Theme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var currentIndex by remember { mutableStateOf(0) }
    val movie = movies[currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Мои любимые фильмы",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        MoviePoster(imageRes = movie.imageRes)

        Spacer(modifier = Modifier.height(16.dp))

        MovieInfo(movie = movie)

        Spacer(modifier = Modifier.height(16.dp))

        NavigationButtons(
            onPrev = { currentIndex = (currentIndex - 1 + movies.size) % movies.size },
            onNext = { currentIndex = (currentIndex + 1) % movies.size }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "${currentIndex + 1} / ${movies.size}",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun MoviePoster(imageRes: Int) {
    Image(
        painter = painterResource(id = imageRes),
        contentDescription = null,
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
            .clip(RoundedCornerShape(12.dp)),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun MovieInfo(movie: Movie) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = movie.title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${movie.year} - ${movie.genre}",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Режиссёр: ${movie.director}",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = movie.description,
                fontSize = 15.sp
            )
        }
    }
}

@Composable
fun NavigationButtons(onPrev: () -> Unit, onNext: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Button(onClick = onPrev) {
            Text("<- Назад")
        }
        Button(onClick = onNext) {
            Text("Вперёд ->")
        }
    }
}
