package com.example.mobileapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mobileapp.data.database.AppDatabase
import com.example.mobileapp.databinding.ActivityMainBinding
import com.example.mobileapp.ui.auth.SignInActivity
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = AppDatabase.getDatabase(this)

        // Display logged in username
        lifecycleScope.launch {
            val user = database.userDao().getLoggedInUser()
            binding.tvWelcome.text = "Welcome, ${user?.name ?: "User"}"
        }

        // Logout Button Action
        binding.btnLogout.setOnClickListener {
            lifecycleScope.launch {
                val user = database.userDao().getLoggedInUser()
                user?.let {
                    it.isLoggedIn = false
                    database.userDao().updateUser(it)
                }
                startActivity(Intent(this@MainActivity, SignInActivity::class.java))
                finish()
            }
        }
    }
}
