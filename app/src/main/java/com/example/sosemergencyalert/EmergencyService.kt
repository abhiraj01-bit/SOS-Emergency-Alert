package com.example.sosemergencyalert

import android.app.Service
import android.content.Intent
import android.telephony.SmsManager
import android.util.Log
import android.widget.Toast

class EmergencyService : Service() {

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        sendEmergencySms()
        return START_STICKY
    }

    private fun sendEmergencySms() {
        val contacts = ContactUtils.getEmergencyContacts(this)

        if (contacts.isEmpty()) {
            Toast.makeText(this, "No emergency contacts found!", Toast.LENGTH_SHORT).show()
            Log.d("EmergencyService", "No contacts saved in SharedPreferences.")
            stopSelf()
            return
        }

        val smsManager = SmsManager.getDefault()
        val message = "SOS! I need help. This is an emergency."

        for (phone in contacts) {
            try {
                smsManager.sendTextMessage(phone, null, message, null, null)
                Log.d("EmergencyService", "SMS sent to $phone")
            } catch (e: Exception) {
                Log.e("EmergencyService", "Failed to send SMS to $phone", e)
            }
        }
    }

    override fun onBind(intent: Intent?) = null
}