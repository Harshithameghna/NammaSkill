package com.harshitha.nammaskill

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView
import com.google.android.material.chip.ChipGroup
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Initialize Views (Matches your IDs in the screenshot)
        val card1 = findViewById<MaterialCardView>(R.id.courseCard1)
        val card2 = findViewById<MaterialCardView>(R.id.courseCard2)
        val card3 = findViewById<MaterialCardView>(R.id.courseCard3)
        val categoryGroup = findViewById<ChipGroup>(R.id.categoryGroup)

        // 2. Setup Buttons list
        val applyButtonIds = listOf(R.id.btnApply1, R.id.btnApply2, R.id.btnApply3)

        // 3. Firebase Instance
        val db = Firebase.firestore

        // 4. Setup Click Listeners for all buttons
        applyButtonIds.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                // Show immediate feedback on phone
                Toast.makeText(this, "Submitting application...", Toast.LENGTH_SHORT).show()

                // Data to send
                val applicationData = hashMapOf(
                    "button_clicked" to id.toString(),
                    "status" to "Applied",
                    "timestamp" to com.google.firebase.Timestamp.now()
                )

                // Send to Firebase
                db.collection("applications").add(applicationData)
                    .addOnSuccessListener {
                        Toast.makeText(this, "SUCCESS: Submitted to Database!", Toast.LENGTH_LONG).show()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(this, "FAILED: ${e.message}", Toast.LENGTH_LONG).show()
                    }
            }
        }

        // 5. Setup Trade Filtering (Based on your previous logic)
        categoryGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            when {
                checkedIds.contains(R.id.sewingChipId) -> {
                    card1.visibility = View.VISIBLE
                    card2.visibility = View.GONE
                    card3.visibility = View.GONE
                }
                else -> {
                    card1.visibility = View.VISIBLE
                    card2.visibility = View.VISIBLE
                    card3.visibility = View.VISIBLE
                }
            }
        }
    }
}