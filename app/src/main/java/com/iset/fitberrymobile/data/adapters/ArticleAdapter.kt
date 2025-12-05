package com.iset.fitberrymobile.data.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.iset.fitberrymobile.R
import com.iset.fitberrymobile.data.models.Article

class ArticleAdapter(
    private var articles: List<Article>,
    private val onDelete: (Article) -> Unit
) : RecyclerView.Adapter<ArticleAdapter.ArticleViewHolder>() {

    inner class ArticleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tv_article_title)
        val tvDescription: TextView = itemView.findViewById(R.id.tv_article_description)
        val tvId: TextView = itemView.findViewById(R.id.tv_article_id)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btn_delete_article)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArticleViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_article, parent, false)
        return ArticleViewHolder(view)
    }

    override fun onBindViewHolder(holder: ArticleViewHolder, position: Int) {
        val article = articles[position]

        holder.tvTitle.text = article.titre
        holder.tvDescription.text = article.description
        holder.tvId.text = "ID: ${article.id}"

        holder.btnDelete.setOnClickListener {
            onDelete(article)
        }
    }

    override fun getItemCount() = articles.size

    fun updateData(newArticles: List<Article>) {
        articles = newArticles
        notifyDataSetChanged()
    }
}