package com.example.signup

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recycler.adapterClass
import com.example.recycler.itemDETAILS
import com.example.signup.databinding.SignInBinding

class LoginInScreen : AppCompatActivity() {
    private lateinit var binding: SignInBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = SignInBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        binding.textSignUp.setOnClickListener{
            val intent = Intent(this, SignUpScreen::class.java)
            startActivity(intent)
            finish()
        }

       binding.signInButton.setOnClickListener {
           if (validateFields()) {
               if (checkCredentials()) {
                   Toast.makeText(this, "Login Successfully", Toast.LENGTH_SHORT).show()
                   val intent = Intent(this, Recycler::class.java)
                   startActivity(intent)
                   finish()

               }
               else{
                   Toast.makeText(this, "Invalid Credentials", Toast.LENGTH_SHORT).show()
               }
           }
       }

    }
    // Apne LoginActivity.kt mein yeh code likhein
    private fun checkCredentials(): Boolean {
        val sharedPreferences = getSharedPreferences("MyCredentials", MODE_PRIVATE)

        // Saved credentials ko retrieve karein
        val savedEmail = sharedPreferences.getString("email", null) // Agar koi value nahi milti toh null return hoga
        val savedPassword = sharedPreferences.getString("password", null)

        // User ne jo input kiya hai, use lein
        val enteredEmail = binding.emailEditText.text.toString()
        val enteredPassword = binding.passwordEditText.text.toString()

        // Saved aur entered credentials ko match karein
        if (enteredEmail == savedEmail && enteredPassword == savedPassword) {
            return true // Credentials match ho gaye
        }
        return false // Match nahi hue
    }


    // Login/Signup Activity ke andar
    private fun validateFields(): Boolean {
        var isValid = true

        // Sabhi error messages ko clear karein
        binding.emailEditText.error = null
        binding.passwordEditText.error = null

        // 2. Email Validation
        val email = binding.emailEditText.text.toString().trim()
        if (email.isEmpty()) {
            binding.emailEditText.setError("Email cannot be empty.", null)
            isValid = false
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            // Basic format check
            binding.emailEditText.setError("Please enter a valid email address.", null)
            isValid = false

        }else if (email != email.lowercase()) {
                // Yahan capital letter ke liye check ho raha hai
                binding.emailEditText.setError("Email should not contain any capital letters.", null)
                isValid = false
        }


        // 3. Password Validation
        val password = binding.passwordEditText.text.toString().trim()
        val passwordPattern = "(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^&*]).{6,}"

        if (password.isEmpty()) {
            binding.passwordEditText.setError("Password cannot be empty.", null)
            isValid = false
        } else if (!password.matches(Regex(passwordPattern))) {
            binding.passwordEditText.setError("Password must contain at least 6 characters, including a lowercase letter, a number, and a special character.", null)
            isValid = false
        }
        return isValid
    }




}