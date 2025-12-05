package com.iset.fitberrymobile.data.models

import com.google.gson.annotations.SerializedName

data class Article(
    @SerializedName("id")
    val id: Long = 0,

    @SerializedName("titre")
    var titre: String = "",

    @SerializedName("description")
    var description: String = "",

    @SerializedName("contenu")
    var contenu: String = ""
)

data class CreateArticleRequest(
    val titre: String,
    val description: String,
    val contenu: String
)

data class UpdateArticleRequest(
    val titre: String,
    val description: String,
    val contenu: String
)