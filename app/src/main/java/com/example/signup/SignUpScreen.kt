package com.example.signup

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.signup.databinding.SignUpBinding
import com.bumptech.glide.Glide



class SignUpScreen : AppCompatActivity() {

    private lateinit var binding: SignUpBinding


    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null){
            Glide.with(this)
                .load(uri)
                .circleCrop()
                .into(binding.profileView)

        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = SignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.profileView.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }


        binding.signupButton.setOnClickListener {
            if (validateFields()) {
                saveCredentials()
                Toast.makeText(this, "Sign Up Successfully", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, LoginInScreen::class.java)
                startActivity(intent)
                finish()
            }
            else{
                Toast.makeText(this, "Invalid Credentials", Toast.LENGTH_SHORT).show()
            }

        }
        binding.textSignIn.setOnClickListener {
            val intent = Intent(this, LoginInScreen::class.java)
            startActivity(intent)
        }
        binding.backView.setOnClickListener {
            val intent = Intent(this, LoginInScreen::class.java)
            startActivity(intent)
            finish()
        }

    }
    private fun saveCredentials() {
        val sharedPreferences = getSharedPreferences("MyCredentials", MODE_PRIVATE)
        val editor = sharedPreferences.edit()

        val email = binding.emailInput.text.toString()
        val password = binding.passwordInput.text.toString()

        // Key-value pairs ke roop mein data save karein
        editor.putString("email", email)
        editor.putString("password", password) // Note: Security ke liye password ko encrypt karna chahiye

        // Changes ko apply karein
        editor.apply()
    }
    private fun validateFields(): Boolean {
        var isValid = true

        // Sabhi error messages ko clear karein
        binding.userName.error = null
        binding.emailInput.error = null
        binding.passwordInput.error = null
        binding.confirmPasswordInput.error = null

        // 1. Name Validation
        val name = binding.userName.text.toString().trim()
        if (name.isEmpty()) {
            binding.userName.setError("Name cannot be empty.", null)
            isValid = false
        }

        // 2. Email Validation
        val email = binding.emailInput.text.toString().trim()
        if (email.isEmpty()) {
            binding.emailInput.setError("Email cannot be empty.", null)
            isValid = false
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            // Basic format check
            binding.emailInput.setError("Please enter a valid email address.", null)
            isValid = false

        } else if (email != email.lowercase()) {
            // Yahan capital letter ke liye check ho raha hai
            binding.emailInput.setError("Email should not contain any capital letters.", null)
            isValid = false
        }

        // 3. Password Validation
        val password = binding.passwordInput.text.toString().trim()
        val passwordPattern = "(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^&*]).{6,}"

        if (password.isEmpty()) {
            binding.passwordInput.setError("Password cannot be empty.", null)
            isValid = false
        } else if (!password.matches(Regex(passwordPattern))) {
            binding.passwordInput.setError(
                "Password must contain at least 6 characters, including a lowercase letter, a number, and a special character.",
                null
            )
            isValid = false
        }

        // 4. Confirm Password Validation
        val confirmPassword = binding.confirmPasswordInput.text.toString().trim()
        if (confirmPassword.isEmpty()) {
            binding.confirmPasswordInput.setError("Confirm Password cannot be empty.", null)
            isValid = false
        } else if (confirmPassword != password) {
            binding.confirmPasswordInput.setError("Passwords do not match.", null)
            isValid = false
        }

        return isValid
    }



}