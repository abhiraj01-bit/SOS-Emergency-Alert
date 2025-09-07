package com.example.sosemergencyalert

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.sosemergencyalert.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Settings"

        setupSettings()
    }

    private fun setupSettings() {
        binding.apply {
            // TODO: Implement settings functionality
            switchAutoLocation.setOnCheckedChangeListener { _, isChecked ->
                // Handle auto location toggle
            }

            switchSoundAlert.setOnCheckedChangeListener { _, isChecked ->
                // Handle sound alert toggle
            }

            switchVibration.setOnCheckedChangeListener { _, isChecked ->
                // Handle vibration toggle
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}