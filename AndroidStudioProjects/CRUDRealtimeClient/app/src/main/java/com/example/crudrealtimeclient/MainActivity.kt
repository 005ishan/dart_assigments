package com.example.crudrealtimeclient

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.crudrealtimeclient.databinding.ActivityMainBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var databaseReference: DatabaseReference
    private lateinit var dischargeReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        databaseReference = FirebaseDatabase.getInstance().getReference("Patient Information")
        dischargeReference = FirebaseDatabase.getInstance().getReference("Discharged Patients")

        binding.searchButton.setOnClickListener {
            val searchId: String = binding.searchId.text.toString()
            if (searchId.isNotEmpty()) {
                readData(searchId)
            } else {
                Toast.makeText(this, "Please enter ID number", Toast.LENGTH_SHORT).show()
            }
        }

        // Discharge Button Click
        binding.dischargeButton.setOnClickListener {
            val patientId = binding.readId.text.toString()
            if (patientId.isNotEmpty()) {
                dischargePatient(patientId)
            } else {
                Toast.makeText(this, "Please search for a patient first", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun readData(patientId: String) {
        databaseReference.child(patientId).get().addOnSuccessListener {
            if (it.exists()) {
                val patientName = it.child("patientName").value.toString()
                val patientBloodGroup = it.child("patientBloodGroup").value.toString()

                Toast.makeText(this, "Results Found", Toast.LENGTH_SHORT).show()
                binding.searchId.text.clear()
                binding.readName.text = patientName
                binding.readClass.text = patientBloodGroup
                binding.readId.text = patientId
            } else {
                Toast.makeText(this, "Patient ID does not exist", Toast.LENGTH_SHORT).show()
            }
        }.addOnFailureListener {
            Toast.makeText(this, "Something went wrong", Toast.LENGTH_SHORT).show()
        }
    }

    private fun dischargePatient(patientId: String) {
        databaseReference.child(patientId).get().addOnSuccessListener { dataSnapshot ->
            if (dataSnapshot.exists()) {
                val patientData = dataSnapshot.value

                // Move patient data to "Discharged Patients" table
                dischargeReference.child(patientId).setValue(patientData)
                    .addOnSuccessListener {
                        // Remove from "Patient Information"
                        databaseReference.child(patientId).removeValue()
                        Toast.makeText(this, "Patient Discharged Successfully", Toast.LENGTH_SHORT).show()
                        binding.readName.text = ""
                        binding.readClass.text = ""
                        binding.readId.text = ""
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Failed to discharge patient", Toast.LENGTH_SHORT).show()
                    }
            } else {
                Toast.makeText(this, "Patient not found", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
