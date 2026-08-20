package com.dxn.wearpoke.data.model

import com.google.gson.annotations.SerializedName

data class PokemonResponse(
    val id: Int,
    val name: String,
    val types: List<TypeEntry>,
    val abilities: List<AbilityEntry>,
    val sprites: Sprites
)

data class TypeEntry(
    val type: TypeInfo
)

data class TypeInfo(
    val name: String
)

data class AbilityEntry(
    val ability: AbilityInfo
)

data class AbilityInfo(
    val name: String
)

data class Sprites(
    val other: OtherSprites?
)

data class OtherSprites(
    @SerializedName("official-artwork")
    val officialArtwork: Artwork
)

data class Artwork(
    @SerializedName("front_default")
    val frontDefault: String?
)

data class SpeciesResponse(
    val id: Int,
    @SerializedName("gender_rate")
    val genderRate: Int
)

data class PokemonDetail(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val types: List<String>,
)
