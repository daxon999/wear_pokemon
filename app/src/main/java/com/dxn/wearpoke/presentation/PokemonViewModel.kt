package com.dxn.wearpoke.presentation

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dxn.wearpoke.data.model.PokemonDetail
import com.dxn.wearpoke.data.repository.PokemonRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.random.Random

sealed class PokemonUiState {
    object Idle : PokemonUiState()
    object Loading : PokemonUiState()
    data class Success(val pokemon: PokemonDetail) : PokemonUiState()
    data class Error(val message: String) : PokemonUiState()
}

class PokemonViewModel : ViewModel() {
    private val repository = PokemonRepository()
    private val _uiState = mutableStateOf<PokemonUiState>(PokemonUiState.Idle)
    val uiState: State<PokemonUiState> = _uiState

    private val seenIds = mutableSetOf<Int>()
    private val totalPokemon = 1010 // Reduced slightly to avoid 404s on newer ones if API not updated

    fun fetchRandomPokemon() {
        if (_uiState.value is PokemonUiState.Loading) return

        viewModelScope.launch {
            _uiState.value = PokemonUiState.Loading
            try {
                val pokemon = withContext(Dispatchers.IO) {
                    var randomId: Int
                    do {
                        randomId = Random.nextInt(1, totalPokemon + 1)
                    } while (seenIds.contains(randomId) && seenIds.size < totalPokemon)
                    
                    if (seenIds.size >= totalPokemon) seenIds.clear()
                    
                    repository.getPokemon(randomId).also {
                        seenIds.add(randomId)
                    }
                }
                _uiState.value = PokemonUiState.Success(pokemon)
            } catch (e: Exception) {
                e.printStackTrace()
                _uiState.value = PokemonUiState.Error("Error: ${e.message}")
            }
        }
    }
}
