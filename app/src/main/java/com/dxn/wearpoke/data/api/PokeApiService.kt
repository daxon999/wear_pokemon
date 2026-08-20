package com.dxn.wearpoke.data.api

import com.dxn.wearpoke.data.model.PokemonResponse
import com.dxn.wearpoke.data.model.SpeciesResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface PokeApiService {
    @GET("pokemon/{id}")
    suspend fun getPokemon(@Path("id") id: Int): PokemonResponse

    @GET("pokemon-species/{id}")
    suspend fun getPokemonSpecies(@Path("id") id: Int): SpeciesResponse
}
