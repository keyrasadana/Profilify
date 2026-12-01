package com.example.profilify;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "Profilify.db";
    // Gua naikin versinya jadi 2, biar database lama di HP lu otomatis ke-reset
    private static final int DATABASE_VERSION = 2;

    public static final String TABLE_USERS = "users";
    public static final String COL_ID = "id";
    public static final String COL_USERNAME = "username";
    public static final String COL_NAMA = "nama";
    public static final String COL_PASSWORD = "password";
    public static final String COL_NOMOR_TELEPON = "nomor_telepon";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USERNAME + " TEXT UNIQUE, " +
                COL_NAMA + " TEXT, " +
                COL_PASSWORD + " TEXT, " +
                COL_NOMOR_TELEPON + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Hapus tabel lama, buat tabel baru (Database ter-reset)
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // --- REGISTRASI (Tanpa Enkripsi) ---
    public boolean registerUser(String username, String nama, String password, String nomorTelepon) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USERNAME, username);
        values.put(COL_NAMA, nama);
        values.put(COL_PASSWORD, password); // Disimpan langsung (plain text)
        values.put(COL_NOMOR_TELEPON, nomorTelepon);

        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    // --- LOGIN (Tanpa Enkripsi) ---
    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();

        // Cek langsung username dan password yang diketik
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + COL_USERNAME + "=? AND " + COL_PASSWORD + "=?",
                new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // --- GET DATA UNTUK HOME ---
    public Cursor getUserData(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + COL_USERNAME + "=?", new String[]{username});
    }

    // --- UPDATE PROFILE ---
    public boolean updateUserProfile(String username, String newNama, String newNomorTelepon) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAMA, newNama);
        values.put(COL_NOMOR_TELEPON, newNomorTelepon);

        int result = db.update(TABLE_USERS, values, COL_USERNAME + "=?", new String[]{username});
        return result > 0;
    }
}