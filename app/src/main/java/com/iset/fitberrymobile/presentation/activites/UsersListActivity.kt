package com.iset.fitberrymobile.presentation.activities

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputEditText
import com.iset.fitberrymobile.R
import com.iset.fitberrymobile.data.adapters.UserAdapter
import com.iset.fitberrymobile.data.models.User
import com.iset.fitberrymobile.presentation.viewmodels.AdminViewModel
import kotlinx.coroutines.launch

class UsersListActivity : AppCompatActivity() {

    private lateinit var rvUsers: RecyclerView
    private lateinit var tvUserCount: TextView
    private lateinit var tvEmptyState: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var etSearch: TextInputEditText

    private lateinit var viewModel: AdminViewModel
    private lateinit var userAdapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_users_list)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        title = "Manage Users"

        viewModel = ViewModelProvider(this)[AdminViewModel::class.java]

        initViews()
        setupRecyclerView()
        setupSearchListener()
        observeViewModel()
    }

    private fun initViews() {
        rvUsers = findViewById(R.id.rv_users)
        tvUserCount = findViewById(R.id.tv_user_count)
        tvEmptyState = findViewById(R.id.tv_empty_state)
        progressBar = findViewById(R.id.progress_bar)
        etSearch = findViewById(R.id.et_search_user)
    }

    private fun setupRecyclerView() {
        userAdapter = UserAdapter(
            users = emptyList(),
            onDelete = { user ->
                confirmDeleteUser(user)
            }
        )

        rvUsers.apply {
            layoutManager = LinearLayoutManager(this@UsersListActivity)
            adapter = userAdapter
            setHasFixedSize(true)
            isNestedScrollingEnabled = true
        }
    }

    private fun setupSearchListener() {
        etSearch.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.searchUsers(s.toString())
            }

            override fun afterTextChanged(s: android.text.Editable?) {}
        })
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

                if (state.filteredUsers.isEmpty() && !state.isLoading) {
                    tvEmptyState.visibility = View.VISIBLE
                    rvUsers.visibility = View.GONE
                } else {
                    tvEmptyState.visibility = View.GONE
                    rvUsers.visibility = View.VISIBLE
                    userAdapter.updateData(state.filteredUsers)
                }

                tvUserCount.text = "Users: ${state.filteredUsers.size}/${state.users.size}"

                state.error?.let { error ->
                    Toast.makeText(this@UsersListActivity, error, Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadUsers()
    }

    private fun confirmDeleteUser(user: User) {
        AlertDialog.Builder(this)
            .setTitle("Delete User?")
            .setMessage("Delete ${user.email}?\nThis action cannot be undone.")
            .setCancelable(false)
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteUser(user.id)
                Toast.makeText(this, "User deleted", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}