package com.dxn.wearpoke.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.material3.*
import coil.compose.AsyncImage
import com.dxn.wearpoke.presentation.components.PokeballBackground
import com.dxn.wearpoke.presentation.components.getPokemonTypeColor

@Composable
fun PokemonScreen(viewModel: PokemonViewModel = viewModel()) {
    val uiState = viewModel.uiState.value

    Box(modifier = Modifier.fillMaxSize()) {
        PokeballBackground()
        
        // Content container
        Box(modifier = Modifier.fillMaxSize()) {
            when (uiState) {
                is PokemonUiState.Idle, is PokemonUiState.Loading -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        if (uiState is PokemonUiState.Loading) {
                            CircularProgressIndicator(modifier = Modifier.size(40.dp))
                        } else {
                            Text(
                                text = "¡Atrápalos ya!",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                        RandomButton(onClick = { viewModel.fetchRandomPokemon() })
                    }
                }
                is PokemonUiState.Success -> {
                    val pokemon = uiState.pokemon
                    
                    // TOP RED PART (ID, Name, Image)
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.5f)
                            .padding(top = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "#${pokemon.id.toString().padStart(3, '0')}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFFCB05),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = pokemon.name,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        AsyncImage(
                            model = pokemon.imageUrl,
                            contentDescription = pokemon.name,
                            modifier = Modifier.size(80.dp),
                            contentScale = ContentScale.Fit,
                            placeholder = null,
                            error = null,
                            onLoading = { println("COIL: Loading ${pokemon.imageUrl}") },
                            onSuccess = { println("COIL: Success ${pokemon.imageUrl}") },
                            onError = { println("COIL: Error ${it.result.throwable.message}") }
                        )
                    }

                    // BOTTOM WHITE PART (Types, Button)
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .fillMaxHeight(0.5f)
                            .padding(bottom = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Spacer(modifier = Modifier.height(15.dp)) // Offset for the center circle
                        
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            pokemon.types.forEach { type ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(getPokemonTypeColor(type))
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = type,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        RandomButton(onClick = { viewModel.fetchRandomPokemon() })
                    }
                }
                is PokemonUiState.Error -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = uiState.message,
                            color = Color.Red,
                            style = MaterialTheme.typography.labelSmall,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        RandomButton(onClick = { viewModel.fetchRandomPokemon() })
                    }
                }
            }
        }
    }
}

@Composable
fun RandomButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth(0.7f)
            .height(36.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF333333),
            contentColor = Color.White
        ),
        shape = RoundedCornerShape(18.dp)
    ) {
        Text(
            text = "ALEATORIO",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 12.sp
        )
    }
}
