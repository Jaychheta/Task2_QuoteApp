package com.codsoft.quoteapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "quotes_db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_QUOTES = "quotes";

    private static final String KEY_ID = "id";
    private static final String KEY_QUOTE_TEXT = "quote_text";
    private static final String KEY_AUTHOR = "author";
    private static final String KEY_DATE_SHOWN = "date_shown";
    private static final String KEY_IS_FAVORITE = "is_favorite";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_QUOTES + " ("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_QUOTE_TEXT + " TEXT NOT NULL,"
                + KEY_AUTHOR + " TEXT,"
                + KEY_DATE_SHOWN + " TEXT,"
                + KEY_IS_FAVORITE + " INTEGER DEFAULT 0"
                + ")";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUOTES);
        onCreate(db);
    }

    public long insertOrUpdateQuote(Quote quote) {
        SQLiteDatabase db = this.getWritableDatabase();
        
        Cursor cursor = db.query(TABLE_QUOTES, new String[]{KEY_ID, KEY_IS_FAVORITE}, 
                KEY_QUOTE_TEXT + "=?", new String[]{quote.getText()}, null, null, null);
        
        long id = -1;
        if (cursor != null && cursor.moveToFirst()) {
            id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID));
            int isFav = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_IS_FAVORITE));
            quote.setId((int) id);
            quote.setFavorite(isFav == 1);
            
            ContentValues values = new ContentValues();
            values.put(KEY_DATE_SHOWN, quote.getDate());
            db.update(TABLE_QUOTES, values, KEY_ID + "=?", new String[]{String.valueOf(id)});
            cursor.close();
        } else {
            ContentValues values = new ContentValues();
            values.put(KEY_QUOTE_TEXT, quote.getText());
            values.put(KEY_AUTHOR, quote.getAuthor());
            values.put(KEY_DATE_SHOWN, quote.getDate());
            values.put(KEY_IS_FAVORITE, quote.isFavorite() ? 1 : 0);
            id = db.insert(TABLE_QUOTES, null, values);
            quote.setId((int) id);
            if (cursor != null) cursor.close();
        }
        db.close();
        return id;
    }

    public void updateFavoriteStatus(int id, boolean isFavorite) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_IS_FAVORITE, isFavorite ? 1 : 0);
        db.update(TABLE_QUOTES, values, KEY_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }
    
    public void deleteQuote(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_QUOTES, KEY_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public List<Quote> getFavoriteQuotes() {
        List<Quote> quoteList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_QUOTES + " WHERE " + KEY_IS_FAVORITE + " = 1 ORDER BY " + KEY_ID + " DESC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Quote quote = new Quote();
                quote.setId(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)));
                quote.setText(cursor.getString(cursor.getColumnIndexOrThrow(KEY_QUOTE_TEXT)));
                quote.setAuthor(cursor.getString(cursor.getColumnIndexOrThrow(KEY_AUTHOR)));
                quote.setDate(cursor.getString(cursor.getColumnIndexOrThrow(KEY_DATE_SHOWN)));
                quote.setFavorite(cursor.getInt(cursor.getColumnIndexOrThrow(KEY_IS_FAVORITE)) == 1);
                quoteList.add(quote);
            } while (cursor.moveToNext());
        }
        if (cursor != null) {
            cursor.close();
        }
        db.close();
        return quoteList;
    }
}
