package com.example.mobileapp.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mobileapp.MainActivity
import com.example.mobileapp.data.database.AppDatabase
import com.example.mobileapp.databinding.ActivitySignInBinding
import com.example.mobileapp.utils.ValidationUtils
import kotlinx.coroutines.launch

class SignInActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignInBinding
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignInBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = AppDatabase.getDatabase(this)

        binding.btnSignIn.setOnClickListener {
            performSignIn()
        }

        binding.tvGoToSignUp.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }
    }

    private fun performSignIn() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        //  Validation for Email
        if (email.isEmpty()) {
            binding.tilEmail.error = "Email cannot be empty"
            binding.tilEmail.isErrorEnabled = true
            return
        } else if (!ValidationUtils.isValidEmail(email)) {
            binding.tilEmail.error = "Please enter a valid email address"
            binding.tilEmail.isErrorEnabled = true
            return
        } else {
            binding.tilEmail.isErrorEnabled = false
        }

        //  Validation for Password
        if (password.isEmpty()) {
            binding.tilPassword.error = "Password is required"
            binding.tilPassword.isErrorEnabled = true
            return
        } else {
            binding.tilPassword.isErrorEnabled = false
        }

        lifecycleScope.launch {
            try {
                val user = database.userDao().getUserByEmail(email)
                
                if (user == null) {
                    // Email not found error
                    binding.tilEmail.error = "This email is not registered"
                    binding.tilEmail.isErrorEnabled = true
                } else if (user.password != password) {
                    // Wrong password error
                    binding.tilPassword.error = "Incorrect password"
                    binding.tilPassword.isErrorEnabled = true
                } else {
                    // Success Login
                    user.isLoggedIn = true
                    database.userDao().updateUser(user)
                    
                    Toast.makeText(this@SignInActivity, "Welcome back, ${user.name}!", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@SignInActivity, MainActivity::class.java))
                    finish()
                }
            } catch (e: Exception) {
                Toast.makeText(this@SignInActivity, "Database Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
