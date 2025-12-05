package com.iset.fitberrymobile.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.iset.fitberrymobile.data.models.User
import com.iset.fitberrymobile.data.models.Article
import com.iset.fitberrymobile.data.repository.AdminRepository
import com.iset.fitberrymobile.data.repository.AdminRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AdminUiState(
    val users: List<User> = emptyList(),
    val filteredUsers: List<User> = emptyList(),
    val articles: List<Article> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val userCount: Int = 0,
    val articleCount: Int = 0
)

class AdminViewModel(
    private val repository: AdminRepository = AdminRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow(AdminUiState())
    val uiState: StateFlow<AdminUiState> = _uiState

    init {
        loadData()
    }

    fun loadData() {
        loadUsers()
        loadArticles()
    }

    // ============ USER METHODS ============
    fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val users = repository.getAllUsers()
                _uiState.value = _uiState.value.copy(
                    users = users,
                    filteredUsers = users,
                    isLoading = false,
                    userCount = users.size,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load users"
                )
            }
        }
    }

    fun searchUsers(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)

        val filtered = if (query.isEmpty()) {
            _uiState.value.users
        } else {
            _uiState.value.users.filter { user ->
                user.email.contains(query, ignoreCase = true)
            }
        }

        _uiState.value = _uiState.value.copy(filteredUsers = filtered)
    }

    fun deleteUser(userId: Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                repository.deleteUser(userId)
                loadUsers()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to delete user: ${e.message}"
                )
            }
        }
    }

    // ============ ARTICLE METHODS ============
    fun loadArticles() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val articles = repository.getAllArticles()
                _uiState.value = _uiState.value.copy(
                    articles = articles,
                    isLoading = false,
                    articleCount = articles.size,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to load articles: ${e.message}"
                )
            }
        }
    }

    fun deleteArticle(articleId: Long) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                repository.deleteArticle(articleId)
                loadArticles()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to delete article: ${e.message}"
                )
            }
        }
    }
}