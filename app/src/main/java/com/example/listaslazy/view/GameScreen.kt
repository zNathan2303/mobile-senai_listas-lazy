package com.example.listaslazy.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.listaslazy.repository.getAllGames
import com.example.listaslazy.repository.getGamesByStudio

@Composable
fun GameScreen(modifier: Modifier = Modifier) {
    var studio by remember {
        mutableStateOf("")
    }

    var gameList by remember {
        mutableStateOf(getAllGames())
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Meus jogos favoritos",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = studio,
            onValueChange = {studio = it},
            modifier = Modifier.fillMaxWidth(),
            label = {Text("Nome estúdio")},
            trailingIcon = {
                IconButton(
                    onClick = {gameList = getGamesByStudio(studio)}
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Ícone de busca"
                    )
                }
            }
        )

        LazyRow() {
            items(gameList) {
                StudioCard(it)
            }
        }

        LazyColumn() {
            items(gameList) {
                GameCard(it)
            }
        }
    }
}
