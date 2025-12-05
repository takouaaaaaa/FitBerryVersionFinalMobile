package com.iset.fitberrymobile.data.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.iset.fitberrymobile.R
import com.iset.fitberrymobile.data.models.User

class UserAdapter(
    private var users: List<User>,
    private val onDelete: (User) -> Unit
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    inner class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvEmail: TextView = itemView.findViewById(R.id.tv_user_email)
        val tvRole: TextView = itemView.findViewById(R.id.tv_user_role)
        val tvId: TextView = itemView.findViewById(R.id.tv_user_id)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btn_delete_user)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]

        holder.tvEmail.text = user.email
        holder.tvRole.text = user.role.name
        holder.tvId.text = "ID: ${user.id}"

        holder.btnDelete.setOnClickListener {
            onDelete(user)
        }
    }

    override fun getItemCount() = users.size

    fun updateData(newUsers: List<User>) {
        users = newUsers
        notifyDataSetChanged()
    }
}