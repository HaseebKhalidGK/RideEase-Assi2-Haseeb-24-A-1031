package com.example.haseeb24_a_1031githubver1assi2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class RideDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "rideease.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_RIDES = "rides";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_ROUTE = "route";
    public static final String COLUMN_DETAILS = "details";
    public static final String COLUMN_TYPE = "type"; // "ACTIVE" or "HISTORY"

    public RideDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_RIDES_TABLE = "CREATE TABLE " + TABLE_RIDES + "("
                + COLUMN_ID + " TEXT PRIMARY KEY,"
                + COLUMN_ROUTE + " TEXT,"
                + COLUMN_DETAILS + " TEXT,"
                + COLUMN_TYPE + " TEXT" + ")";
        db.execSQL(CREATE_RIDES_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RIDES);
        onCreate(db);
    }

    public void addRide(RideItem ride, String type) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, ride.getId());
        values.put(COLUMN_ROUTE, ride.getRoute());
        values.put(COLUMN_DETAILS, ride.getDetails());
        values.put(COLUMN_TYPE, type);
        db.insertWithOnConflict(TABLE_RIDES, null, values, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
    }

    public List<RideItem> getRidesByType(String type) {
        List<RideItem> rideList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RIDES, new String[]{COLUMN_ID, COLUMN_ROUTE, COLUMN_DETAILS},
                COLUMN_TYPE + "=?", new String[]{type}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String id = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String route = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROUTE));
                String details = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DETAILS));
                rideList.add(new RideItem(id, route, details));
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return rideList;
    }

    public void insertSampleDataIfEmpty() {
        if (getRidesByType("ACTIVE").isEmpty()) {
            addRide(new RideItem("1", "Airport to Downtown", "$24.50 • Ongoing"), "ACTIVE");
            addRide(new RideItem("2", "Station to University", "$10.00 • Scheduled"), "ACTIVE");
            addRide(new RideItem("3", "Mall to Residential", "$15.75 • En Route"), "ACTIVE");
        }
        if (getRidesByType("HISTORY").isEmpty()) {
            addRide(new RideItem("101", "Airport Dropoff", "$24.50 • Completed"), "HISTORY");
            addRide(new RideItem("102", "Downtown Office", "$12.00 • Completed"), "HISTORY");
        }
    }
}
