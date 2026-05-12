package com.finsight.app.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.finsight.app.databinding.ActivityLoginBinding
import com.finsight.app.ui.MainActivity
import com.finsight.app.viewmodel.AuthViewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Check if already logged in
        viewModel.checkSession(this)
        viewModel.authState.observe(this) { state ->
            when (state) {
                is AuthViewModel.AuthState.Authenticated -> navigateToMain()
                else -> { /* show login form */ }
            }
        }

        binding.btnSubmit.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            viewModel.signIn(this, name)
        }
    }

    private fun navigateToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}