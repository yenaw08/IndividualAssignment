package com.example.individualassignment;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class Database extends SQLiteOpenHelper {

    public static final String DBNAME = "ElectricityDB";

    public Database(Context context) {
        super(context, DBNAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE bill(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "month TEXT," +
                        "unit INTEGER," +
                        "rebate INTEGER," +
                        "total REAL," +
                        "finalcost REAL)"
        );

    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS bill");
        onCreate(db);

    }

    public boolean insertData(
            String month,
            int unit,
            int rebate,
            double total,
            double finalcost){

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues cv =
                new ContentValues();

        cv.put("month", month);
        cv.put("unit", unit);
        cv.put("rebate", rebate);
        cv.put("total", total);
        cv.put("finalcost", finalcost);

        long result =
                db.insert(
                        "bill",
                        null,
                        cv);

        return result != -1;
    }

    public Cursor getAllData(){

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM bill",
                null);
    }

    public Cursor getOneData(String id){

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM bill WHERE id=?",
                new String[]{id});
    }

    public boolean updateData(
            String id,
            String month,
            int unit,
            int rebate,
            double total,
            double finalcost){

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues cv =
                new ContentValues();

        cv.put("month", month);
        cv.put("unit", unit);
        cv.put("rebate", rebate);
        cv.put("total", total);
        cv.put("finalcost", finalcost);

        int result =
                db.update(
                        "bill",
                        cv,
                        "id=?",
                        new String[]{id});

        return result > 0;
    }

    public boolean deleteData(String id){

        SQLiteDatabase db =
                this.getWritableDatabase();

        int result =
                db.delete(
                        "bill",
                        "id=?",
                        new String[]{id});

        return result > 0;
    }
}