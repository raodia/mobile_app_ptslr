package com.example.help_please;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.Date;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "MyApp.db";
    public static final String TABLE_NAME = "Users";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_LOGIN = "login";
    public static final String COLUMN_PASS = "password";
    public static final String COLUMN_EMAIL = "email";
    public static final String COLUMN_PHONE = "phone";
    public static final String COLUMN_REGDATE = "date_registration";
    public static final String COLUMN_IMAGEPATH = "image";


    public static final String RECORDS_TABLE = "Records";
    public static final String RECORDS_COLUMN_USERID = "userid";
    public static final String RECORDS_COLUMN_HEADER = "header";
    public static final String RECORDS_COLUMN_TEXT = "maintext";
    public static final String RECORDS_COLUMN_IMAGE = "imagepath";

    public DatabaseHelper(@Nullable Context context) {
        super(context, DB_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL( "create table " + TABLE_NAME + " (id integer primary key autoincrement, login text unique not null, password text not null, email text not null, phone text not null, date_registration text not null, image text)" );
        db.execSQL( "create table " + RECORDS_TABLE + " (id integer primary key autoincrement, userid text not null, header text not null, maintext text, imagepath text, foreign key(userid) references Users(id))" );

    }

    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL( "drop table if exists " + TABLE_NAME );
        db.execSQL( "drop table if exists " + RECORDS_TABLE );

        onCreate(db);
    }

    public boolean insertUser( String login, String password, String email, String phone ) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_LOGIN, login);
        cv.put(COLUMN_PASS, password);
        cv.put(COLUMN_EMAIL, email);
        cv.put(COLUMN_PHONE, phone);
        Date somedate = new Date();
//        LocalDateTime currentTime = new LocalDateTime.now(ZoneId.systemDefault());
        cv.put(COLUMN_REGDATE, somedate.toString());
        Long result = db.insert(TABLE_NAME, null, cv);
        if ( result == -1 ) {
            return false;
        }
        else {
            return true;
        }
    }

    public void deleteUser ( String userid ) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("delete from " + TABLE_NAME + " where id=" + userid);
    }

    public boolean insertRecord( String userid, String header, String text ) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(RECORDS_COLUMN_USERID, userid);
        cv.put(RECORDS_COLUMN_HEADER, header );
        cv.put(RECORDS_COLUMN_TEXT, text);
        Long result = db.insert(RECORDS_TABLE, null, cv);
        if ( result == -1 ) {
            return false;
        }
        else {
            return true;
        }
    }

    public Cursor showDataUser() {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select * from " + TABLE_NAME, null);
        return cursor;
    }

    public Cursor showDataRecords () {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select * from " + RECORDS_TABLE, null);
        return cursor;
    }

    public Cursor showRecordsOneUser (String userid) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select * from " + RECORDS_TABLE + " where userid = " + userid, null);
        return cursor;
    }
}
