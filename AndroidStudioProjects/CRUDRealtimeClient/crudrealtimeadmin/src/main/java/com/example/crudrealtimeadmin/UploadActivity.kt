package com.example.crudrealtimeadmin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.crudrealtimeadmin.databinding.ActivityUploadBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class  UploadActivity : AppCompatActivity() {
    private lateinit var binding: ActivityUploadBinding
    private lateinit var databaseReference: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityUploadBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.saveButton.setOnClickListener{
            val patientName =binding.uploadPatientName.text.toString()
            val patientId =binding.uploadPatientId.text.toString()
            val patientBloodGroup =binding.uploadPatientBloodGroup.text.toString()

            databaseReference=FirebaseDatabase.getInstance().getReference("Patient information")
            val patientData = PatientData(patientName,patientId,patientBloodGroup)
            databaseReference.child(patientId).setValue(patientData).addOnSuccessListener {
                binding.uploadPatientName.text.clear()
                binding.uploadPatientId.text.clear()
                binding.uploadPatientBloodGroup.text.clear()

                Toast.makeText(this,"Data Saved",Toast.LENGTH_SHORT).show()
                val intent = Intent(this@UploadActivity,MainActivity::class.java)
                finish()
            }

        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}