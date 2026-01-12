package com.example.ex_05; // Make sure this matches your package

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    // Using TextInputEditText for Material Design
    TextInputEditText etName, etFrom, etTo, etDate;
    Button btnBook;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize Firestore
        db = FirebaseFirestore.getInstance();

        // 2. Link Views
        etName = findViewById(R.id.etName);
        etFrom = findViewById(R.id.etFrom);
        etTo = findViewById(R.id.etTo);
        etDate = findViewById(R.id.etDate);
        btnBook = findViewById(R.id.btnBook);

        // 3. Setup Date Picker (Real App Feel)
        etDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        // 4. Handle Booking
        btnBook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bookTicket();
            }
        });
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        // Format: DD/MM/YYYY
                        etDate.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year);
                    }
                }, year, month, day);
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000); // Disable past dates
        datePickerDialog.show();
    }

    private void bookTicket() {
        String name = etName.getText().toString().trim();
        String from = etFrom.getText().toString().trim();
        String to = etTo.getText().toString().trim();
        String date = etDate.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(from) || TextUtils.isEmpty(to) || TextUtils.isEmpty(date)) {
            Toast.makeText(this, "Please enter all travel details", Toast.LENGTH_SHORT).show();
            return;
        }

        // Show loading state (Optional)
        btnBook.setText("BOOKING...");
        btnBook.setEnabled(false);

        Map<String, Object> ticket = new HashMap<>();
        ticket.put("passenger", name);
        ticket.put("from_city", from);
        ticket.put("to_city", to);
        ticket.put("date", date);
        ticket.put("timestamp", System.currentTimeMillis());

        db.collection("kk_travels_bookings")
                .add(ticket)
                .addOnSuccessListener(new OnSuccessListener<DocumentReference>() {
                    @Override
                    public void onSuccess(DocumentReference documentReference) {
                        Toast.makeText(MainActivity.this, "Booking Confirmed! Reference ID: " + documentReference.getId(), Toast.LENGTH_LONG).show();
                        clearFields();
                        btnBook.setText("SEARCH FLIGHTS");
                        btnBook.setEnabled(true);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(MainActivity.this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        btnBook.setText("SEARCH FLIGHTS");
                        btnBook.setEnabled(true);
                    }
                });
    }

    private void clearFields() {
        etName.setText("");
        etFrom.setText("");
        etTo.setText("");
        etDate.setText("");
        etName.requestFocus();
    }
}