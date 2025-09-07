package com.example.sosemergencyalert

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sosemergencyalert.databinding.ItemEmergencyContactBinding
import com.example.sosemergencyalert.data.EmergencyContact

class EmergencyContactsAdapter(
    private val contacts: List<EmergencyContact>,
    private val onDeleteClick: (EmergencyContact) -> Unit
) : RecyclerView.Adapter<EmergencyContactsAdapter.ContactViewHolder>() {

    inner class ContactViewHolder(private val binding: ItemEmergencyContactBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(contact: EmergencyContact) {
            binding.apply {
                textContactName.text = contact.name
                textContactPhone.text = contact.phoneNumber

                btnDeleteContact.setOnClickListener {
                    onDeleteClick(contact)
                }

                // Optional: Add call functionality
                root.setOnClickListener {
                    // You can add call functionality here if needed
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val binding = ItemEmergencyContactBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ContactViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        holder.bind(contacts[position])
    }

    override fun getItemCount(): Int = contacts.size
}