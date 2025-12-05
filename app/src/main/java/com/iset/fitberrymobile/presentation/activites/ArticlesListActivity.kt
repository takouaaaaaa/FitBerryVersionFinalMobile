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
import com.iset.fitberrymobile.R
import com.iset.fitberrymobile.data.adapters.ArticleAdapter
import com.iset.fitberrymobile.data.models.Article
import com.iset.fitberrymobile.presentation.viewmodels.AdminViewModel
import kotlinx.coroutines.launch

class ArticlesListActivity : AppCompatActivity() {

    private lateinit var rvArticles: RecyclerView
    private lateinit var tvArticleCount: TextView
    private lateinit var tvEmptyState: TextView
    private lateinit var progressBar: ProgressBar

    private lateinit var viewModel: AdminViewModel
    private lateinit var articleAdapter: ArticleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_articles_list)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        title = "Manage Articles"

        viewModel = ViewModelProvider(this)[AdminViewModel::class.java]

        initViews()
        setupRecyclerView()
        observeViewModel()
    }

    private fun initViews() {
        rvArticles = findViewById(R.id.rv_articles)
        tvArticleCount = findViewById(R.id.tv_article_count)
        tvEmptyState = findViewById(R.id.tv_empty_state)
        progressBar = findViewById(R.id.progress_bar)
    }

    private fun setupRecyclerView() {
        articleAdapter = ArticleAdapter(
            articles = emptyList(),
            onDelete = { article ->
                confirmDeleteArticle(article)
            }
        )

        rvArticles.apply {
            layoutManager = LinearLayoutManager(this@ArticlesListActivity)
            adapter = articleAdapter
            setHasFixedSize(true)
            isNestedScrollingEnabled = true
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

                if (state.articles.isEmpty() && !state.isLoading) {
                    tvEmptyState.visibility = View.VISIBLE
                    rvArticles.visibility = View.GONE
                } else {
                    tvEmptyState.visibility = View.GONE
                    rvArticles.visibility = View.VISIBLE
                    articleAdapter.updateData(state.articles)
                }

                tvArticleCount.text = "Articles: ${state.articleCount}"

                state.error?.let { error ->
                    Toast.makeText(this@ArticlesListActivity, error, Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadArticles()
    }

    private fun confirmDeleteArticle(article: Article) {
        AlertDialog.Builder(this)
            .setTitle("Delete Article?")
            .setMessage("Delete '${article.titre}'?\nThis action cannot be undone.")
            .setCancelable(false)
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteArticle(article.id)
                Toast.makeText(this, "Article deleted", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}