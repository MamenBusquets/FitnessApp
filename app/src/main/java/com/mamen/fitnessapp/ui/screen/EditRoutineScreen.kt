package com.mamen.fitnessapp.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.mamen.fitnessapp.ui.theme.FitnessAppTheme

@Composable
fun EditRoutineScreen() {
    Column() {
        //LazyColumn d'exercicis

        // Dialog per afegir exercici

        //Botó per guardar rutina

    }
}


@Preview(showBackground = true)
@Composable
fun EditRoutineScreenPreview() {
    FitnessAppTheme() {
        EditRoutineScreen()
    }
}