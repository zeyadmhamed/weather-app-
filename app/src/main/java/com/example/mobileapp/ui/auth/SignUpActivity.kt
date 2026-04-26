package com.example.mobileapp.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mobileapp.data.database.AppDatabase
import com.example.mobileapp.data.model.User
import com.example.mobileapp.databinding.ActivitySignUpBinding
import com.example.mobileapp.utils.ValidationUtils
import kotlinx.coroutines.launch

class SignUpActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignUpBinding
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = AppDatabase.getDatabase(this)

        binding.btnSignUp.setOnClickListener {
            performSignUp()
        }

        binding.tvGoToSignIn.setOnClickListener {
            startActivity(Intent(this, SignInActivity::class.java))
            finish()
        }
    }

    private fun performSignUp() {
        val name = binding.etName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (name.isEmpty()) {
            binding.tilName.error = "Name is required"
            return
        } else {
            binding.tilName.error = null
        }

        if (!ValidationUtils.isValidEmail(email)) {
            binding.tilEmail.error = "Invalid email format"
            return
        } else {
            binding.tilEmail.error = null
        }

        if (!ValidationUtils.isValidPassword(password)) {
            binding.tilPassword.error = "Password must be at least 6 characters"
            return
        } else {
            binding.tilPassword.error = null
        }

        lifecycleScope.launch {
            val existingUser = database.userDao().getUserByEmail(email)
            if (existingUser != null) {
                Toast.makeText(this@SignUpActivity, "Email already exists", Toast.LENGTH_SHORT).show()
            } else {
                val user = User(name = name, email = email, password = password)
                database.userDao().insertUser(user)
                Toast.makeText(this@SignUpActivity, "Registration successful", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
