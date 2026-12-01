package com.example.profilify;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class EditProfileActivity extends AppCompatActivity {

    TextInputEditText etNama, etNomor;
    MaterialButton btnSave;
    DatabaseHelper db;
    String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        db = new DatabaseHelper(this);
        etNama = findViewById(R.id.etEditNama);
        etNomor = findViewById(R.id.etEditNomor);
        btnSave = findViewById(R.id.btnSaveProfile);

        currentUsername = getIntent().getStringExtra("USERNAME");

        Cursor cursor = db.getUserData(currentUsername);
        if (cursor.moveToFirst()) {
            etNama.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_NAMA)));
            etNomor.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_NOMOR_TELEPON)));
        }
        cursor.close();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newNama = etNama.getText().toString().trim();
                String newNomor = etNomor.getText().toString().trim();

                if (newNama.isEmpty() || newNomor.isEmpty()) {
                    Toast.makeText(EditProfileActivity.this, "Data tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                } else {
                    boolean isUpdated = db.updateUserProfile(currentUsername, newNama, newNomor);
                    if (isUpdated) {
                        Toast.makeText(EditProfileActivity.this, "Profil berhasil diupdate!", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(EditProfileActivity.this, "Gagal mengupdate profil.", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}