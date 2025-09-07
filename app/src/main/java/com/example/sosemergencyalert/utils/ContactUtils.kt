package com.example.sosemergencyalert

import android.content.Context
import android.widget.Toast

object ContactUtils {

    private val emergencyServiceNumbers = listOf("911", "112", "999", "000", "118", "119", "110", "108", "102", "101")

    fun isEmergencyServiceNumber(phoneNumber: String): Boolean {
        val cleanNumber = phoneNumber.replace(Regex("[^0-9]"), "")
        return emergencyServiceNumbers.any { cleanNumber.endsWith(it) || cleanNumber == it }
    }

    fun getEmergencyContacts(context: Context): List<String> {
        val sharedPref = context.getSharedPreferences("sos_emergency_contacts", Context.MODE_PRIVATE)
        val contactsString = sharedPref.getString("contacts", "") ?: ""
        return if (contactsString.isNotEmpty()) {
            contactsString.split(",").filter { it.isNotBlank() && !isEmergencyServiceNumber(it) }
        } else emptyList()
    }

    fun saveEmergencyContacts(context: Context, contacts: List<String>) {
        val sharedPref = context.getSharedPreferences("sos_emergency_contacts", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString("contacts", contacts.joinToString(","))
            apply()
        }
    }

    fun addEmergencyContact(context: Context, phoneNumber: String): Boolean {
        if (isEmergencyServiceNumber(phoneNumber)) {
            Toast.makeText(context, "Cannot add emergency service number!", Toast.LENGTH_SHORT).show()
            return false
        }

        val contacts = getEmergencyContacts(context).toMutableList()
        if (!contacts.contains(phoneNumber)) {
            contacts.add(phoneNumber)
            saveEmergencyContacts(context, contacts)
            return true
        }

        Toast.makeText(context, "Contact already added!", Toast.LENGTH_SHORT).show()
        return false
    }
}