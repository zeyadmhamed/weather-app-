package com.example.mobileapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.example.mobileapp.ui.auth.SignInActivity

// This file is being kept for backward compatibility/reference but should be cleaned up.
// The main logic is now in com.example.mobileapp.ui.auth.SignInActivity
class loginactivity : AppCompatActivity() {
    override fun onResume() {
        super.onResume()
        // Automatically redirect to the correct SignInActivity in the UI package
        startActivity(Intent(this, SignInActivity::class.java))
        finish()
    }
}
