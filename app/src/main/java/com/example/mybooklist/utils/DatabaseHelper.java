package com.example.mybooklist.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.widget.Toast;

import java.time.Instant;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private Context context;
    private static final String DATABASE_NAME = "MyBookList.db";
    private static final int DATABASE_VERSION = 2;

    //First Table info

    private static final String TABLE_NAME1 = "users";
    private static final String COLUMN_ID1 = "user_id";
    private static final String COLUMN_NAME = "user_name";
    private static final String COLUMN_EMAIL = "user_email";
    private static final String COLUMN_PHONE = "user_phone_number";
    private static final String COLUMN_PASSWORD = "user_password";
    private static final String COLUMN_DATETIME = "created_at";


//
//    //Second Table info
//
    private static final String TABLE_NAME2 = "books";
    private static final String COLUMN_ID2 = "book_id";
    private static final String COLUMN_AUTHOR = "author_name";
    private static final String COLUMN_NAME2 = "book_name";
    private static final String COLUMN_DESCRIPTION = "book_description";
    private static final String COLUMN_STATUS = "book_status";
    private static final String COLUMN_PAGE = "page_numbers";
    private static final String COLUMN_CURRENT_PAGE = "current_page";






    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String firstTableQuery = "CREATE TABLE " + TABLE_NAME1 + " (" + COLUMN_ID1 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " Text, "+
                COLUMN_EMAIL + " Text, "+
                COLUMN_PHONE + " Text, "+
                COLUMN_PASSWORD + " Text, "+
                COLUMN_DATETIME + " Text);";

        String secondTableQuery = "CREATE TABLE " + TABLE_NAME2 + " (" + COLUMN_ID2 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_AUTHOR + " Text, "+
                COLUMN_NAME2 + " Text, "+
                COLUMN_DESCRIPTION + " Text, "+
                COLUMN_STATUS + " Text, "+
                COLUMN_PAGE + " INTEGER, "+
                COLUMN_CURRENT_PAGE + " INTEGER, "+
                COLUMN_ID1 + " INTEGER NOT NULL, "+
                COLUMN_DATETIME + " Text, "+
                "FOREIGN KEY(user_id) REFERENCES users(user_id) ON DELETE CASCADE);";





        db.execSQL(firstTableQuery);
        db.execSQL(secondTableQuery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME1);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME2);
        onCreate(db);
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void createAccount(String userName, String userEmail, String userPhoneNumber, String userPassword){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        LocalDateTime timeDate = LocalDateTime.now();

        cv.put(COLUMN_NAME, userName);
        cv.put(COLUMN_EMAIL, userEmail);
        cv.put(COLUMN_PHONE, userPhoneNumber);
        cv.put(COLUMN_PASSWORD, userPassword);
        cv.put(COLUMN_DATETIME, timeDate.toString());

        long result = db.insert(TABLE_NAME1, null, cv);

        if (result == -1){
            Toast.makeText(context, "Failed", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(context, "Account Created Successfully", Toast.LENGTH_SHORT).show();
        }

    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void createBook( String authorName, String bookName, String bookDescription, String bookStatus, int pageNumbers, int currentPage, int user_id){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        LocalDateTime timeDate = LocalDateTime.now();

        cv.put(COLUMN_AUTHOR, authorName);
        cv.put(COLUMN_NAME2, bookName);
        cv.put(COLUMN_DESCRIPTION, bookDescription);
        cv.put(COLUMN_STATUS, bookStatus);
        cv.put(COLUMN_PAGE, pageNumbers);
        cv.put(COLUMN_CURRENT_PAGE, currentPage);
        cv.put(COLUMN_ID1, user_id);
        cv.put(COLUMN_DATETIME, timeDate.toString());

        long result = db.insert(TABLE_NAME2, null, cv);

        if (result == -1){
            Toast.makeText(context, "Failed Adding book to database", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(context, "Book ADDES Successfully", Toast.LENGTH_SHORT).show();
        }

    }


    public  ArrayList<String> getEmails(){
        ArrayList<String> emails = new ArrayList<>();

        String query = "SELECT user_email FROM " + TABLE_NAME1;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        if (db != null){
            cursor = db.rawQuery(query, null);
        }

        while (cursor.moveToNext()){
            emails.add(cursor.getString(0));
        }

        return  emails;
    }


    public String getEmailPassword(String email){
        String query = "SELECT "+ COLUMN_PASSWORD +" FROM " + TABLE_NAME1 + " WHERE " + COLUMN_EMAIL + " = ?;" ;
        SQLiteDatabase db = this.getReadableDatabase();
        String password ="";
        Cursor cursor = null;
        if (db != null){
            cursor = db.rawQuery(query, new String[]{email});
        }


        while (cursor.moveToNext()){
            password = (cursor.getString(0));
        }
        return password;

    }


    public ArrayList<String>  getPhoneNumbers(){
        String query = "SELECT "+ COLUMN_PHONE +" FROM " + TABLE_NAME1+";";
        SQLiteDatabase db = this.getReadableDatabase();
        ArrayList<String> phones = new ArrayList<>();
        Cursor cursor = null;
        if (db != null){
            cursor = db.rawQuery(query, null);
        }


        while (cursor.moveToNext()){
             phones.add(cursor.getString(0));
        }
        return phones;

    }


    public  ArrayList<String> getBooks(Integer userID){
        String query = "SELECT "+ COLUMN_NAME2 +" FROM " + TABLE_NAME2+ " WHERE " + COLUMN_ID1 + " = ?;";
        SQLiteDatabase db = this.getReadableDatabase();
        ArrayList<String> phones = new ArrayList<>();
        Cursor cursor = null;
        if (db != null){
            cursor = db.rawQuery(query, new String[]{userID.toString()});
        }


        while (cursor.moveToNext()){
            phones.add(cursor.getString(0));
        }
        return phones;

    }

    public  int getUserId(String email){
        String query = "SELECT "+ COLUMN_ID1 +" FROM " + TABLE_NAME1 + " WHERE " + COLUMN_EMAIL + " = ?;";
        SQLiteDatabase db = this.getReadableDatabase();
        int userId = 0;
        Cursor cursor = null;
        if (db != null){
            cursor = db.rawQuery(query, new String[]{email});
        }

        while (cursor.moveToNext()){
            userId = Integer.parseInt(cursor.getString(0));
        }


        return userId;

    }


    public Cursor fetchAllData(Integer userID){
        String query = "SELECT * FROM " + TABLE_NAME2+ " WHERE " + COLUMN_ID1 + " = ?;";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        if (db != null){
            cursor = db.rawQuery(query, new String[]{userID.toString()});
        }
        return cursor;

    }


    public void updateBook(Integer bookID, String authorName, String bookName, String bookDescription, String bookStatus, int pageNumbers, int currentPage, Integer user_id){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COLUMN_AUTHOR, authorName);
        cv.put(COLUMN_NAME2, bookName);
        cv.put(COLUMN_DESCRIPTION, bookDescription);
        cv.put(COLUMN_STATUS, bookStatus);
        cv.put(COLUMN_PAGE, pageNumbers);
        cv.put(COLUMN_CURRENT_PAGE, currentPage);

        long result = db.update(TABLE_NAME2, cv, " user_id = ? and book_id = ?", new String[]{user_id.toString(), bookID.toString()});

        if (result == -1){
            Toast.makeText(context, "Failed updating book to database", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(context, "Book updated Successfully", Toast.LENGTH_SHORT).show();
        }

    }
}


