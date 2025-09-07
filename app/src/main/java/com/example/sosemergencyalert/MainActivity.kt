package com.example.sosemergencyalert

import android.Manifest
import android.app.PendingIntent
import android.content.*
import android.content.pm.PackageManager
import android.hardware.camera2.CameraManager
import android.location.Location
import android.net.Uri
import android.os.*
import android.telephony.SmsManager
import android.util.Log
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.sosemergencyalert.databinding.ActivityMainBinding
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var vibrator: Vibrator
    private lateinit var cameraManager: CameraManager
    private var cameraId: String? = null
    private var isFlashlightOn = false
    private var sosCountdown = 0
    private val sosHandler = Handler(Looper.getMainLooper())
    private var currentLocation: Location? = null

    private val emergencyServiceNumbers = listOf("911", "112", "999", "000", "118", "119", "110", "108", "102", "101")

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.values.all { it }
        if (allGranted) {
            Toast.makeText(this, "All permissions granted", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Some permissions denied. App may not work properly.", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initializeComponents()
        setupClickListeners()
        requestPermissions()
        getCurrentLocation()
    }

    private fun initializeComponents() {
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
        cameraManager = getSystemService(CAMERA_SERVICE) as CameraManager

        try {
            cameraId = cameraManager.cameraIdList[0]
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun setupClickListeners() {
        binding.apply {
            btnSosAlert.setOnClickListener { startSosCountdown() }
            btnEmergencyCall.setOnClickListener { makeEmergencyCall() }
            btnFlashlight.setOnClickListener { toggleFlashlight() }
            btnEmergencyContacts.setOnClickListener {
                startActivity(Intent(this@MainActivity, EmergencyContactsActivity::class.java))
            }
            btnSettings.setOnClickListener {
                startActivity(Intent(this@MainActivity, SettingsActivity::class.java))
            }
        }
    }

    private fun requestPermissions() {
        val permissions = arrayOf(
            Manifest.permission.CALL_PHONE,
            Manifest.permission.SEND_SMS,
            Manifest.permission.RECEIVE_SMS,
            Manifest.permission.READ_SMS,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.CAMERA,
            Manifest.permission.READ_CONTACTS,
            Manifest.permission.VIBRATE
        )

        val permissionsToRequest = permissions.filter {
            ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED
        }

        if (permissionsToRequest.isNotEmpty()) {
            permissionLauncher.launch(permissionsToRequest.toTypedArray())
        }
    }

    private fun getCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) return

        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            currentLocation = location
        }
    }

    private fun startSosCountdown() {
        sosCountdown = 5
        binding.btnSosAlert.text = "Cancelling in ${sosCountdown}s"
        binding.btnSosAlert.isEnabled = false

        val countdownRunnable = object : Runnable {
            override fun run() {
                sosCountdown--
                if (sosCountdown > 0) {
                    binding.btnSosAlert.text = "Cancelling in ${sosCountdown}s"
                    sosHandler.postDelayed(this, 1000)
                } else {
                    triggerSosAlert()
                    binding.btnSosAlert.text = "SOS ALERT"
                    binding.btnSosAlert.isEnabled = true
                }
            }
        }

        sosHandler.postDelayed(countdownRunnable, 1000)

        binding.btnSosAlert.setOnClickListener {
            sosHandler.removeCallbacksAndMessages(null)
            binding.btnSosAlert.text = "SOS ALERT"
            binding.btnSosAlert.isEnabled = true
            setupClickListeners()
            Toast.makeText(this, "SOS Alert Cancelled", Toast.LENGTH_SHORT).show()
        }
    }

    private fun triggerSosAlert() {
        if (vibrator.hasVibrator()) {
            val pattern = longArrayOf(0, 500, 200, 500, 200, 500)
            vibrator.vibrate(VibrationEffect.createWaveform(pattern, -1))
        }

        for (i in 0..5) {
            sosHandler.postDelayed({ toggleFlashlight() }, (i * 300).toLong())
        }

        sendEmergencySms()
        Toast.makeText(this, "SOS Alert Triggered!", Toast.LENGTH_LONG).show()
    }

    private fun makeEmergencyCall() {
        val emergencyNumber = "112"

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED) {
            val callIntent = Intent(Intent.ACTION_CALL).apply {
                data = Uri.parse("tel:$emergencyNumber")
            }
            startActivity(callIntent)
        } else {
            Toast.makeText(this, "Phone permission required", Toast.LENGTH_SHORT).show()
        }
    }

    private fun toggleFlashlight() {
        cameraId?.let { id ->
            try {
                cameraManager.setTorchMode(id, !isFlashlightOn)
                isFlashlightOn = !isFlashlightOn
                binding.btnFlashlight.text = if (isFlashlightOn) "Turn Off Flash" else "Flashlight"
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this, "Flashlight error", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun sendEmergencySms() {
        val message = buildString {
            append("🚨 EMERGENCY ALERT 🚨\n")
            append("I need immediate help!\n")
            currentLocation?.let {
                append("Location: https://maps.google.com/?q=${it.latitude},${it.longitude}\n")
            }
            append("Time: ${java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date())}\n")
            append("Sent from SOS Emergency App")
        }

        val contacts = getEmergencyContacts()
        if (contacts.isEmpty()) {
            Toast.makeText(this, "No emergency contacts saved!", Toast.LENGTH_LONG).show()
            return
        }

        var sentCount = 0
        val smsManager = SmsManager.getDefault()

        contacts.forEach { number ->
            if (!isEmergencyServiceNumber(number)) {
                try {
                    smsManager.sendTextMessage(number, null, message, null, null)
                    sentCount++
                    Log.i("SOS", "SMS sent via SmsManager to: $number")
                } catch (e: Exception) {
                    Log.e("SOS", "SmsManager failed: ${e.message}")
                    // FALLBACK TO INTENT
                    sendSmsUsingIntent(number, message)
                }
            }
        }

        Toast.makeText(this, "SMS triggered to $sentCount contacts", Toast.LENGTH_SHORT).show()
    }
    private fun sendSmsUsingIntent(number: String, message: String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("smsto:$number")
            putExtra("sms_body", message)
        }

        try {
            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                Toast.makeText(this, "No default SMS app found", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Failed to launch SMS app: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun getEmergencyContacts(): List<String> {
        val sharedPref = getSharedPreferences("sos_emergency_contacts", Context.MODE_PRIVATE)
        val contactsString = sharedPref.getString("contacts", "") ?: ""
        return if (contactsString.isNotEmpty()) {
            contactsString.split(",").filter { it.isNotBlank() && !isEmergencyServiceNumber(it) }
        } else emptyList()
    }

    private fun isEmergencyServiceNumber(phoneNumber: String): Boolean {
        val clean = phoneNumber.replace(Regex("[^0-9]"), "")
        return emergencyServiceNumbers.any { clean.endsWith(it) || clean == it }
    }

    override fun onDestroy() {
        super.onDestroy()
        sosHandler.removeCallbacksAndMessages(null)
        if (isFlashlightOn) toggleFlashlight()
    }
}