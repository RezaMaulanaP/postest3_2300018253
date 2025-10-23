package com.example.postest3_2300018253;

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.postest3_2300018253.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fullName = intent.getStringExtra(DATA_FULLNAME)
        val username = intent.getStringExtra(DATA_USERNAME)
        val age = intent.getStringExtra(DATA_AGE)
        val email = intent.getStringExtra(DATA_EMAIL)
        val gender = intent.getStringExtra(DATA_GENDER)

        binding.tvFullName.text = "Full Name: $fullName"
        binding.tvUsername.text = "Username: $username"
        binding.tvAge.text = "Age: $age"
        binding.tvEmail.text = "Email: $email"
        binding.tvGender.text = "Gender: $gender"
    }

    companion object {
        const val DATA_FULLNAME = "data_fullname"
        const val DATA_USERNAME = "data_username"
        const val DATA_AGE = "data_age"
        const val DATA_EMAIL = "data_email"
        const val DATA_GENDER = "data_gender"
    }
}

