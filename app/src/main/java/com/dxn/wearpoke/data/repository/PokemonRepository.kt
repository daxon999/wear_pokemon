package com.dxn.wearpoke.data.repository

import com.dxn.wearpoke.data.api.PokeApiService
import com.dxn.wearpoke.data.model.PokemonDetail
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.security.SecureRandom
import java.security.cert.X509Certificate
import java.util.concurrent.TimeUnit
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

class PokemonRepository {

    private fun getUnsafeOkHttpClient(): OkHttpClient {
        try {
            val trustAllCerts = arrayOf<TrustManager>(object : X509TrustManager {
                override fun checkClientTrusted(chain: Array<out X509Certificate>?, authType: String?) {}
                override fun checkServerTrusted(chain: Array<out X509Certificate>?, authType: String?) {}
                override fun getAcceptedIssuers(): Array<X509Certificate> = arrayOf()
            })

            val sslContext = SSLContext.getInstance("SSL")
            sslContext.init(null, trustAllCerts, SecureRandom())
            val sslSocketFactory = sslContext.socketFactory

            return OkHttpClient.Builder()
                .sslSocketFactory(sslSocketFactory, trustAllCerts[0] as X509TrustManager)
                .hostnameVerifier { _, _ -> true }
                .connectTimeout(15, TimeUnit.SECONDS)
                .readTimeout(15, TimeUnit.SECONDS)
                .build()
        } catch (e: Exception) {
            throw RuntimeException(e)
        }
    }

    private val api = Retrofit.Builder()
        .baseUrl("https://pokeapi.co/api/v2/")
        .client(getUnsafeOkHttpClient())
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(PokeApiService::class.java)

    suspend fun getPokemon(id: Int): PokemonDetail {
        val pokemon = api.getPokemon(id)
        // val species = api.getPokemonSpecies(id) // Optional for now, but available

        return PokemonDetail(
            id = pokemon.id,
            name = pokemon.name.replaceFirstChar { it.uppercase() },
            imageUrl = pokemon.sprites.other?.officialArtwork?.frontDefault ?: "",
            types = pokemon.types.map { it.type.name.replaceFirstChar { t -> t.uppercase() } }
        )
    }
}
