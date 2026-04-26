package com.example.mobileapp.ui.weather

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mobileapp.data.database.AppDatabase
import com.example.mobileapp.databinding.ActivityWeatherBinding
import com.example.mobileapp.ui.auth.SignInActivity
import kotlinx.coroutines.launch

class WeatherActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWeatherBinding
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeatherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = AppDatabase.getDatabase(this)

        lifecycleScope.launch {
            val user = database.userDao().getLoggedInUser()
            binding.tvWelcome.text = "Welcome, ${user?.name ?: "User"}!"
        }

        binding.btnLogout.setOnClickListener {
            logout()
        }
    }

    private fun logout() {
        lifecycleScope.launch {
            val user = database.userDao().getLoggedInUser()
            user?.let {
                it.isLoggedIn = false
                database.userDao().updateUser(it)
            }
            startActivity(Intent(this@WeatherActivity, SignInActivity::class.java))
            finish()
        }
    }
}
