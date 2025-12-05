package com.iset.fitberrymobile.data.repository

import com.iset.fitberrymobile.data.models.User
import com.iset.fitberrymobile.data.models.Article

interface AdminRepository {

    // ============ USER METHODS ============
    suspend fun getAllUsers(): List<User>

    suspend fun getUserById(userId: Long): User?

    suspend fun updateUser(userId: Long, user: User): User

    suspend fun deleteUser(userId: Long)

    // ============ ARTICLE METHODS ============
    suspend fun getAllArticles(): List<Article>

    suspend fun deleteArticle(articleId: Long)
}