package com.iset.fitberrymobile.presentation.viewmodels.admindashboard

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.iset.fitberrymobile.R
import com.iset.fitberrymobile.presentation.activities.ArticlesListActivity
import com.iset.fitberrymobile.presentation.activities.UsersListActivity
import com.iset.fitberrymobile.presentation.viewmodels.AdminViewModel
import kotlinx.coroutines.launch

class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var tvUsersCount: TextView
    private lateinit var tvArticlesCount: TextView
    private lateinit var btnManageUsers: MaterialButton
    private lateinit var btnManageArticles: MaterialButton
    private lateinit var btnLogout: MaterialButton

    private lateinit var viewModel: AdminViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        viewModel = ViewModelProvider(this)[AdminViewModel::class.java]

        initViews()
        setupClickListeners()
        observeViewModel()
    }

    private fun initViews() {
        tvUsersCount = findViewById(R.id.tv_users_count)
        tvArticlesCount = findViewById(R.id.tv_articles_count)
        btnManageUsers = findViewById(R.id.btn_manage_users)
        btnManageArticles = findViewById(R.id.btn_manage_articles)
        btnLogout = findViewById(R.id.btn_logout)
    }

    private fun setupClickListeners() {
        btnManageUsers.setOnClickListener {
            startActivity(Intent(this@AdminDashboardActivity, UsersListActivity::class.java))
        }

        btnManageArticles.setOnClickListener {
            startActivity(Intent(this@AdminDashboardActivity, ArticlesListActivity::class.java))
        }

        btnLogout.setOnClickListener {
            finish()
            Toast.makeText(this@AdminDashboardActivity, "Logged out successfully", Toast.LENGTH_SHORT).show()
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                tvUsersCount.text = state.userCount.toString()
                tvArticlesCount.text = state.articleCount.toString()

                state.error?.let { error ->
                    Toast.makeText(this@AdminDashboardActivity, error, Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadData()
    }
}