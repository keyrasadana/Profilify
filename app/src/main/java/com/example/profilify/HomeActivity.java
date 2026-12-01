package com.example.profilify;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;

public class HomeActivity extends AppCompatActivity {

    TextView tvUsername, tvNama, tvNomor;
    MaterialButton btnEdit, btnLogout;
    DatabaseHelper db;
    String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        db = new DatabaseHelper(this);
        tvUsername = findViewById(R.id.tvHomeUsername);
        tvNama = findViewById(R.id.tvHomeNama);
        tvNomor = findViewById(R.id.tvHomeNomor);
        btnEdit = findViewById(R.id.btnEditProfile);
        btnLogout = findViewById(R.id.btnLogout);

        currentUsername = getIntent().getStringExtra("USERNAME");

        loadUserData();

        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, EditProfileActivity.class);
                intent.putExtra("USERNAME", currentUsername);
                startActivity(intent);
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "Logged out successfully", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadUserData() {
        Cursor cursor = db.getUserData(currentUsername);
        if (cursor.moveToFirst()) {
            String nama = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_NAMA));
            String nomor = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_NOMOR_TELEPON));

            tvUsername.setText(currentUsername);
            tvNama.setText(nama);
            tvNomor.setText(nomor);
        }
        cursor.close();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserData();
    }
}