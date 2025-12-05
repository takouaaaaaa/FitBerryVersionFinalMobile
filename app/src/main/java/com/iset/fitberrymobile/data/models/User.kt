package com.iset.fitberrymobile.data.models

import com.google.gson.annotations.SerializedName

enum class Role {
    CLIENT, NUTRITIONNISTE, ADMIN
}

data class User(
    @SerializedName("id")
    val id: Long = 0,

    @SerializedName("email")
    var email: String = "",

    @SerializedName("motDePasse")
    var motDePasse: String = "",

    @SerializedName("role")
    var role: Role = Role.CLIENT
) {
    fun getRoleColor(): Int {
        return when (role) {
            Role.ADMIN -> com.iset.fitberrymobile.R.color.orange_primary
            Role.NUTRITIONNISTE -> com.iset.fitberrymobile.R.color.lime
            Role.CLIENT -> com.iset.fitberrymobile.R.color.purple_500
        }
    }
}