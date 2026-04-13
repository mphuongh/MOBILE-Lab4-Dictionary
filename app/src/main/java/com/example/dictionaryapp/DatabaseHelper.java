package com.example.dictionaryapp;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "dictionary.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_WORDS = "words";
    public static final String COL_ID = "id";
    public static final String COL_WORD = "word";
    public static final String COL_DEFINITION = "definition";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_WORDS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_WORD + " TEXT UNIQUE, "
                + COL_DEFINITION + " TEXT)";
        db.execSQL(createTable);

        insertSampleData(db);
    }

    private void insertSampleData(SQLiteDatabase db) {
        db.execSQL("INSERT INTO words(word, definition) VALUES ('apple', 'A round fruit with red, green, or yellow skin.')");
        db.execSQL("INSERT INTO words(word, definition) VALUES ('application', 'A computer program designed to perform a specific task.')");
        db.execSQL("INSERT INTO words(word, definition) VALUES ('banana', 'A long curved fruit with a yellow skin.')");
        db.execSQL("INSERT INTO words(word, definition) VALUES ('cat', 'A small domesticated animal often kept as a pet.')");
        db.execSQL("INSERT INTO words(word, definition) VALUES ('dictionary', 'A reference book or database containing words and their meanings.')");
        db.execSQL("INSERT INTO words(word, definition) VALUES ('dog', 'A domesticated mammal known for loyalty.')");
        db.execSQL("INSERT INTO words(word, definition) VALUES ('hello', 'A greeting used when meeting someone.')");
        db.execSQL("INSERT INTO words(word, definition) VALUES ('world', 'The earth, together with all of its countries and peoples.')");
        db.execSQL("INSERT INTO words(word, definition) VALUES ('computer', 'An electronic device for storing and processing data.')");
        db.execSQL("INSERT INTO words(word, definition) VALUES ('programming', 'The process of writing computer programs.')");
        db.execSQL("INSERT INTO words(word, definition) VALUES ('android', 'A mobile operating system developed by Google.')");
        db.execSQL("INSERT INTO words(word, definition) VALUES ('studio', 'A room where an artist, photographer, or programmer works.')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_WORDS);
        onCreate(db);
    }

    public Word getExactWord(String inputWord) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT word, definition FROM " + TABLE_WORDS + " WHERE LOWER(word) = LOWER(?)",
                new String[]{inputWord}
        );

        Word word = null;
        if (cursor.moveToFirst()) {
            String foundWord = cursor.getString(0);
            String definition = cursor.getString(1);
            word = new Word(foundWord, definition);
        }

        cursor.close();
        db.close();
        return word;
    }

    public ArrayList<Word> getSuggestedWords(String inputWord) {
        ArrayList<Word> wordList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT word, definition FROM " + TABLE_WORDS + " WHERE LOWER(word) LIKE LOWER(?) ORDER BY word ASC",
                new String[]{"%" + inputWord + "%"}
        );

        if (cursor.moveToFirst()) {
            do {
                String word = cursor.getString(0);
                String definition = cursor.getString(1);
                wordList.add(new Word(word, definition));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return wordList;
    }
}