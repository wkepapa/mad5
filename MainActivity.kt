package com.example.madexp05
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etAge: EditText
    private lateinit var tvOutput: TextView
    private lateinit var sharedPreferences: SharedPreferences
    companion object {
        private const val PREFS_NAME = "user_prefs"
        private const val KEY_NAME = "name"
        private const val KEY_EMAIL = "email"
        private const val KEY_AGE = "age"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etAge = findViewById(R.id.etAge)
        tvOutput = findViewById(R.id.tvOutput)
        val btnSave: Button = findViewById(R.id.btnSave)
        val btnLoad: Button = findViewById(R.id.btnLoad)
        val btnClear: Button = findViewById(R.id.btnClear)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        btnSave.setOnClickListener {
            if (validateInputs()) {
                saveData()
            }
        }
        btnLoad.setOnClickListener {
            loadData()
        }
        btnClear.setOnClickListener {
            clearData()
        }
    }
    private fun validateInputs(): Boolean {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val ageText = etAge.text.toString().trim()
        if (name.isEmpty()) {
            etName.error = "Name cannot be empty"
            etName.requestFocus()
            return false
        }
        if (email.isEmpty()) {
            etEmail.error = "Email cannot be empty"
            etEmail.requestFocus()
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Enter a valid email"
            etEmail.requestFocus()
            return false
        }
        if (ageText.isEmpty()) {
            etAge.error = "Age cannot be empty"
            etAge.requestFocus()
            return false
        }
        val age = ageText.toIntOrNull()
        if (age == null || age <= 0) {
            etAge.error = "Enter a valid age"
            etAge.requestFocus()
            return false
        }
        return true
    }
    private fun saveData() {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val age = etAge.text.toString().trim()
        sharedPreferences.edit().putString(KEY_NAME, name).putString(KEY_EMAIL, email).putString(KEY_AGE, age).apply()
        tvOutput.text = "Saved Data:\nName: $name\nEmail: $email\nAge: $age"
        Toast.makeText(this, "Data saved successfully", Toast.LENGTH_SHORT).show()
    }
    private fun loadData() {
        val name = sharedPreferences.getString(KEY_NAME, "") ?: ""
        val email = sharedPreferences.getString(KEY_EMAIL, "") ?: ""
        val age = sharedPreferences.getString(KEY_AGE, "") ?: ""
        if (name.isEmpty() && email.isEmpty() && age.isEmpty()) {
            tvOutput.text = "No data found"
            Toast.makeText(this, "No saved data found", Toast.LENGTH_SHORT).show()
            return
        }
        etName.setText(name)
        etEmail.setText(email)
        etAge.setText(age)
        tvOutput.text = "Loaded Data:\nName: $name\nEmail: $email\nAge: $age"
        Toast.makeText(this, "Data loaded successfully", Toast.LENGTH_SHORT).show()
    }
    private fun clearData() {
        sharedPreferences.edit().clear().apply()
        etName.text?.clear()
        etEmail.text?.clear()
        etAge.text?.clear()
        tvOutput.text = "Stored data will appear here"
        Toast.makeText(this, "Data cleared", Toast.LENGTH_SHORT).show()
    }
}
