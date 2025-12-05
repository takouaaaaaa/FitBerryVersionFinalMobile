package com.iset.fitberrymobile

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.iset.fitberrymobile.presentation.viewmodels.admindashboard.AdminDashboardActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Redirect to AdminDashboard immediately
        val intent = Intent(this, AdminDashboardActivity::class.java)
        startActivity(intent)
        finish() // Close MainActivity so user can't go back to it
    }
}