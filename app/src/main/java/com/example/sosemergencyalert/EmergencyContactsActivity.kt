package com.example.sosemergencyalert

import android.content.Context
import android.os.Bundle
import android.text.InputType
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class EmergencyContactsActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private var contacts = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_emergency_contacts)

        listView = findViewById(R.id.listView)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        contacts = getEmergencyContacts().toMutableList()
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, contacts)
        listView.adapter = adapter

        btnAdd.setOnClickListener {
            showAddContactDialog()
        }

        listView.setOnItemLongClickListener { _, _, position, _ ->
            showRemoveDialog(position)
            true
        }
    }

    private fun showAddContactDialog() {
        val input = EditText(this)
        input.hint = "Enter phone number"
        input.inputType = InputType.TYPE_CLASS_PHONE

        AlertDialog.Builder(this)
            .setTitle("Add Emergency Contact")
            .setView(input)
            .setPositiveButton("Add") { _, _ ->
                val phone = input.text.toString().trim()
                if (phone.isNotEmpty() && !contacts.contains(phone)) {
                    contacts.add(phone)
                    saveEmergencyContacts(contacts)
                    adapter.notifyDataSetChanged()
                    Toast.makeText(this, "Contact Added", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Invalid or duplicate contact", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showRemoveDialog(position: Int) {
        AlertDialog.Builder(this)
            .setTitle("Remove Contact")
            .setMessage("Remove ${contacts[position]} from emergency contacts?")
            .setPositiveButton("Remove") { _, _ ->
                contacts.removeAt(position)
                saveEmergencyContacts(contacts)
                adapter.notifyDataSetChanged()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun getEmergencyContacts(): List<String> {
        val sharedPref = getSharedPreferences("sos_emergency_contacts", Context.MODE_PRIVATE)
        val contactsString = sharedPref.getString("contacts", "") ?: ""
        return if (contactsString.isNotEmpty()) {
            contactsString.split(",")
        } else {
            emptyList()
        }
    }

    private fun saveEmergencyContacts(contacts: List<String>) {
        val sharedPref = getSharedPreferences("sos_emergency_contacts", Context.MODE_PRIVATE)
        sharedPref.edit().putString("contacts", contacts.joinToString(",")).apply()
    }
}