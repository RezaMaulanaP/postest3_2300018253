package com.example.postest3_2300018253

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.postest3_2300018253.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val fullName = binding.etFullName.text.toString()
            val username = binding.etUsername.text.toString()
            val age = binding.etAge.text.toString()
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()
            val confirmPassword = binding.etConfirmPassword.text.toString()
            val gender = when {
                binding.rbMale.isChecked -> "Laki-laki"
                binding.rbFemale.isChecked -> "Perempuan"
                else -> ""
            }

            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() ||
                email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || gender.isEmpty()
            ) {
                Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Password tidak cocok", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra(ResultActivity.DATA_FULLNAME,fullName)
            intent.putExtra(ResultActivity.DATA_USERNAME, username)
            intent.putExtra(ResultActivity.DATA_AGE, age)
            intent.putExtra(ResultActivity.DATA_EMAIL, email)
            intent.putExtra(ResultActivity.DATA_GENDER, gender)
            startActivity(intent)
        }
    }
}