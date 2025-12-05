package com.iset.fitberrymobile.data.repository

import com.iset.fitberrymobile.data.api.ApiService
import com.iset.fitberrymobile.data.api.RetrofitClient
import com.iset.fitberrymobile.data.models.User
import com.iset.fitberrymobile.data.models.Article

class AdminRepositoryImpl(
    private val apiService: ApiService = RetrofitClient.apiService
) : AdminRepository {

    // ============ USER METHODS ============
    override suspend fun getAllUsers(): List<User> {
        try {
            val response = apiService.getAllUsers()
            return if (response.isSuccessful) {
                response.body() ?: emptyList()
            } else {
                throw Exception("Failed to fetch users: ${response.message()}")
            }
        } catch (e: Exception) {
            throw Exception("Error fetching users: ${e.message}")
        }
    }

    override suspend fun getUserById(userId: Long): User? {
        try {
            val response = apiService.getUserById(userId)
            return if (response.isSuccessful) {
                response.body()
            } else {
                throw Exception("User not found")
            }
        } catch (e: Exception) {
            throw Exception("Error fetching user: ${e.message}")
        }
    }

    override suspend fun updateUser(userId: Long, user: User): User {
        try {
            val response = apiService.updateUser(userId, user)
            return if (response.isSuccessful) {
                response.body() ?: throw Exception("Empty response")
            } else {
                throw Exception("Failed to update user: ${response.message()}")
            }
        } catch (e: Exception) {
            throw Exception("Error updating user: ${e.message}")
        }
    }

    override suspend fun deleteUser(userId: Long) {
        try {
            val response = apiService.deleteUser(userId)
            if (!response.isSuccessful) {
                throw Exception("Failed to delete user: ${response.message()}")
            }
        } catch (e: Exception) {
            throw Exception("Error deleting user: ${e.message}")
        }
    }

    // ============ ARTICLE METHODS ============
    override suspend fun getAllArticles(): List<Article> {
        try {
            val response = apiService.getAllArticlesForAdmin()
            return if (response.isSuccessful) {
                response.body() ?: emptyList()
            } else {
                throw Exception("Failed to fetch articles: ${response.message()}")
            }
        } catch (e: Exception) {
            throw Exception("Error fetching articles: ${e.message}")
        }
    }

    override suspend fun deleteArticle(articleId: Long) {
        try {
            val response = apiService.adminDeleteArticle(articleId)
            if (!response.isSuccessful) {
                throw Exception("Failed to delete article: ${response.message()}")
            }
        } catch (e: Exception) {
            throw Exception("Error deleting article: ${e.message}")
        }
    }
}