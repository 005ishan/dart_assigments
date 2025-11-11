package com.example.crudrealtimeadmin

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.crudrealtimeadmin.databinding.ActivityUpdateBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class UpdateActivity : AppCompatActivity() {
    private lateinit var binding : ActivityUpdateBinding
    private lateinit var databaseReference: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.updateButton.setOnClickListener {
            val referencePatientId = binding.referencePatientId.text.toString()
            val updatePatientName = binding.updatePatientName.text.toString()
            val updatePatientBloodGroup = binding.updatePatientBloodGroup.text.toString()

            updateData(referencePatientId,updatePatientName,updatePatientBloodGroup)
        }
    }
    private fun updateData(patientId: String, patientName: String, patientBloodGroup: String) {
        databaseReference = FirebaseDatabase.getInstance().getReference("Patient Information")
        val patientData = mapOf<String,String>(
            "patientId" to patientId,
            "patientName" to patientName,
            "patientBloodGroup" to patientBloodGroup
        )
        databaseReference.child(patientId).updateChildren(patientData).addOnSuccessListener {
            binding.referencePatientId.text.clear()
            binding.updatePatientName.text.clear()
            binding.updatePatientBloodGroup.text.clear()
            Toast.makeText(this,"Successfully Updated",Toast.LENGTH_SHORT).show()
        }.addOnFailureListener{
            Toast.makeText(this,"Failed to Update",Toast.LENGTH_SHORT).show()
        }}
}