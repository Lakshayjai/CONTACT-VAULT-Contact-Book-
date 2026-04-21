package com.example.portfolioapp;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {
    EditText etName, etPhone; TextView tvContacts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        tvContacts = findViewById(R.id.tvContacts);

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            String name = etName.getText().toString();
            String phone = etPhone.getText().toString();
            tvContacts.append("
" + name + " - " + phone);
        });
    }
}
