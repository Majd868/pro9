package com.example.clientmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "client_manager.db";
    public static final int DB_VERSION = 2; // bumped because we added 'amount'

    // users
    public static final String T_USERS = "users";
    public static final String U_ID = "id";
    public static final String U_USERNAME = "username";
    public static final String U_PASSWORD = "password";

    // clients
    public static final String T_CLIENTS = "clients";
    public static final String C_ID = "id";
    public static final String C_NAME = "name";
    public static final String C_PHONE = "phone";
    public static final String C_EMAIL = "email";
    public static final String C_AMOUNT = "amount";

    public DBHelper(Context ctx) { super(ctx, DB_NAME, null, DB_VERSION); }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + T_USERS + " (" +
                U_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                U_USERNAME + " TEXT UNIQUE NOT NULL, " +
                U_PASSWORD + " TEXT NOT NULL" +
                ");");

        db.execSQL("CREATE TABLE " + T_CLIENTS + " (" +
                C_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                C_NAME + " TEXT NOT NULL, " +
                C_PHONE + " TEXT, " +
                C_EMAIL + " TEXT, " +
                C_AMOUNT + " REAL DEFAULT 0" +
                ");");

        // Seed demo user
        ContentValues cv = new ContentValues();
        cv.put(U_USERNAME, "admin");
        cv.put(U_PASSWORD, "1234");
        db.insert(T_USERS, null, cv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            try {
                db.execSQL("ALTER TABLE " + T_CLIENTS + " ADD COLUMN " + C_AMOUNT + " REAL DEFAULT 0");
            } catch (Exception e) {
                // Fallback: recreate
                db.execSQL("DROP TABLE IF EXISTS " + T_CLIENTS);
                db.execSQL("DROP TABLE IF EXISTS " + T_USERS);
                onCreate(db);
                return;
            }
        }
    }

    // --- Users ---
    public boolean addUser(String username, String password) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(U_USERNAME, username);
        cv.put(U_PASSWORD, password);
        long id = db.insert(T_USERS, null, cv);
        return id > 0;
    }

    public boolean loginUser(String username, String password) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(T_USERS, new String[]{U_ID},
                U_USERNAME + "=? AND " + U_PASSWORD + "=?",
                new String[]{username, password}, null, null, null);
        boolean ok = c != null && c.moveToFirst();
        if (c != null) c.close();
        return ok;
    }

    // --- Clients ---
    public long addClient(String name, String phone, String email, double amount) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(C_NAME, name);
        cv.put(C_PHONE, phone);
        cv.put(C_EMAIL, email);
        cv.put(C_AMOUNT, amount);
        return db.insert(T_CLIENTS, null, cv);
    }

    public List<ModelClient1> getAllClients(String orderBy, boolean asc) {
        List<ModelClient1> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String order = null;
        if (orderBy != null) {
            order = (orderBy.equals("amount") ? C_AMOUNT : C_NAME) + (asc ? " ASC" : " DESC");
        }
        Cursor c = db.query(T_CLIENTS, null, null, null, null, null, order);
        if (c != null) {
            while (c.moveToNext()) {
                ModelClient1 m = new ModelClient1(
                        c.getLong(c.getColumnIndexOrThrow(C_ID)),
                        c.getString(c.getColumnIndexOrThrow(C_NAME)),
                        c.getString(c.getColumnIndexOrThrow(C_PHONE)),
                        c.getString(c.getColumnIndexOrThrow(C_EMAIL)),
                        c.getDouble(c.getColumnIndexOrThrow(C_AMOUNT))
                );
                list.add(m);
            }
            c.close();
        }
        return list;
    }

    public ModelClient1 getClient(long id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(T_CLIENTS, null, C_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);
        if (c != null && c.moveToFirst()) {
            ModelClient1 m = new ModelClient1(
                    c.getLong(c.getColumnIndexOrThrow(C_ID)),
                    c.getString(c.getColumnIndexOrThrow(C_NAME)),
                    c.getString(c.getColumnIndexOrThrow(C_PHONE)),
                    c.getString(c.getColumnIndexOrThrow(C_EMAIL)),
                    c.getDouble(c.getColumnIndexOrThrow(C_AMOUNT))
            );
            c.close();
            return m;
        }
        if (c != null) c.close();
        return null;
    }

    public boolean updateClient(long id, String name, String phone, String email, double amount) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(C_NAME, name);
        cv.put(C_PHONE, phone);
        cv.put(C_EMAIL, email);
        cv.put(C_AMOUNT, amount);
        int rows = db.update(T_CLIENTS, cv, C_ID + "=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public boolean deleteClient(long id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(T_CLIENTS, C_ID + "=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }
}
