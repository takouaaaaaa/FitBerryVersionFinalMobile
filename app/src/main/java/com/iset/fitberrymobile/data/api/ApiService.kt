package com.iset.fitberrymobile.data.api

import com.iset.fitberrymobile.data.models.User
import com.iset.fitberrymobile.data.models.Article
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // ============ USER ENDPOINTS ============
    @GET("/api/admin/users")
    suspend fun getAllUsers(): Response<List<User>>

    @GET("/api/admin/users/{userId}")
    suspend fun getUserById(@Path("userId") userId: Long): Response<User>

    @PUT("/api/admin/users/{userId}")
    suspend fun updateUser(
        @Path("userId") userId: Long,
        @Body user: User
    ): Response<User>

    @DELETE("/api/admin/users/{userId}")
    suspend fun deleteUser(@Path("userId") userId: Long): Response<Void>

    // ============ ARTICLE ENDPOINTS ============
    @GET("/api/articles/admin/all")
    suspend fun getAllArticlesForAdmin(): Response<List<Article>>

    @DELETE("/api/articles/admin/{articleId}")
    suspend fun adminDeleteArticle(@Path("articleId") articleId: Long): Response<Void>

    @GET("/api/articles")
    suspend fun getAllArticles(): Response<List<Article>>

    @GET("/api/articles/{id}")
    suspend fun getArticleById(@Path("id") id: Long): Response<Article>
}