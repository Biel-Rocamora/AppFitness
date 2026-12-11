package org.insbaixcamp.appfitnessa.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.insbaixcamp.appfitnessa.ui.theme.AppFitnessATheme

@Composable
fun RutineScreen() {
    Column(Modifier.fillMaxWidth().fillMaxHeight()) {
        Text("Routine")
        LazyColumn(Modifier.fillMaxWidth()) { }
        Button(
            onClick = { /*TODO*/ },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)
        ) {
            Text("Afegir rutina")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RoutineScreenPreview() {
    AppFitnessATheme {
        RutineScreen()
    }
}
