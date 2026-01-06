package com.example.simulasibillhotelgyta;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelperGyta extends SQLiteOpenHelper {

    public static final String DB_NAME = "billhotelgyta.db";
    public static final int DB_VERSION = 1;

    public DatabaseHelperGyta(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE bill_hotel (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nama TEXT," +
                        "lama INTEGER," +
                        "kamar TEXT," +
                        "biaya_lain INTEGER," +
                        "kotor INTEGER," +
                        "diskon INTEGER," +
                        "bersih INTEGER)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS bill_hotel");
        onCreate(db);
    }
}
