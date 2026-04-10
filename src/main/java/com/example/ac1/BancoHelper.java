package com.example.ac1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BancoHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME="meubanco.db";
    private static final int DATABASE_VERSION = 1;

    // TABELAS NECESSARIAS
    private static final String TABLE_NAME="usuarios";
    private static final String COLUMN_ID="id";
    private static final String COLUMN_NAME="nome";
    private static final String COLUMN_PHONE="telefone";
    private static final String COLUMN_EMAIL="e-mail";
    private static final String COLUMN_TYPE="familiaridade";
    private static final String COLUMN_CITY="cidade";
    private static final String COLUMN_FAVORITE = "0";

    public BancoHelper(Context context) {
        super(context, DATABASE_NAME,null, DATABASE_VERSION);
    }

    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE="CREATE TABLE" + TABLE_NAME + "(" + COLUMN_ID + "INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_NAME + "TEXT, " + COLUMN_EMAIL + "TEXT, " + COLUMN_PHONE + "TEXT, " + COLUMN_TYPE + "TEXT, " + COLUMN_CITY + "TEXT, " + COLUMN_FAVORITE + ")";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS" +TABLE_NAME);
        onCreate(db);
    }

    public void inserirUsuarios(String nome, String email, String phone, String type, String city, String favorite) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, nome);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PHONE, phone);
        values.put(COLUMN_TYPE, type);
        values.put(COLUMN_CITY, city);
        values.put(COLUMN_FAVORITE, favorite);
    }

    public Cursor listUsers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM" + TABLE_NAME,null);
    }
}
