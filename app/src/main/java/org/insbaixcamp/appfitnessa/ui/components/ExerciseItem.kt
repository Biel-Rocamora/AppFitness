package org.insbaixcamp.appfitnessa.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import org.insbaixcamp.appfitnessa.R
import org.insbaixcamp.appfitnessa.model.Exercise

@Composable
fun ExerciseItem(exercise: Exercise) {
    val locale = LocalConfiguration.current.locales[0]
    val imageUrl = remember(exercise.gifUrl) {
        when {
            exercise.gifUrl.startsWith("http://") || exercise.gifUrl.startsWith("https://") -> exercise.gifUrl
            exercise.gifUrl.startsWith("/") -> "https://oss.exercisedb.dev${exercise.gifUrl}"
            else -> "https://oss.exercisedb.dev/${exercise.gifUrl}"
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = exercise.name,
                placeholder = painterResource(R.drawable.ic_launcher_foreground),
                error = painterResource(R.drawable.ic_launcher_foreground),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Column(
                modifier = Modifier
                    .padding(start = 12.dp)
                    .weight(1f)
            ) {
                Text(
                    text = exercise.name.replaceFirstChar {
                        if (it.isLowerCase()) it.titlecase(locale) else it.toString()
                    },
                    fontSize = 16.sp,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = exercise.bodyParts.joinToString(),
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Preview
@Composable
fun ExerciseItemPreview() {
    val exercise = Exercise(
        exerciseId = "1",
        name = "Pull-ups",
        gifUrl = "https://lorem.com/400/400",
        bodyParts = listOf("esquena"),
        equipments = listOf("barra"),
        targetMuscles = listOf("dorsals"),
        instructions = listOf("Fes flexions de braços a la barra")
    )
    ExerciseItem(exercise)
}
