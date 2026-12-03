package com.example.dailyanchor;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** SQLite persistence for daily mood and journal entries. */
public class EntryDatabase extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "dailyanchor.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE = "daily_entries";

    public EntryDatabase(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (day TEXT PRIMARY KEY, mood TEXT, diary_text TEXT NOT NULL DEFAULT '', photo_uri TEXT)");
        String[] moods = {"NEUTRAL", "ANGRY", "HAPPY", "HAPPY", "ANXIOUS", "HAPPY", "HAPPY", "NEUTRAL", "SAD", "ANXIOUS", "SAD", "HAPPY", "NEUTRAL"};
        for (int i = 0; i < moods.length; i++) {
            ContentValues row = new ContentValues();
            row.put("day", String.format(Locale.US, "2026-10-%02d", i + 1));
            row.put("mood", moods[i]);
            row.put("diary_text", "");
            db.insert(TABLE, null, row);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Add schema migrations here when the version changes.
    }

    public void save(String day, Mood mood, String text, String photo) {
        ContentValues row = new ContentValues();
        row.put("day", day);
        if (mood == null) row.putNull("mood"); else row.put("mood", mood.name());
        row.put("diary_text", text == null ? "" : text);
        if (photo == null) row.putNull("photo_uri"); else row.put("photo_uri", photo);
        getWritableDatabase().insertWithOnConflict(TABLE, null, row, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public DemoSession.Entry getEntry(String day) {
        try (Cursor cursor = getReadableDatabase().query(TABLE,
                new String[]{"mood", "diary_text", "photo_uri"}, "day = ?", new String[]{day}, null, null, null)) {
            if (!cursor.moveToFirst()) return null;
            return new DemoSession.Entry(Mood.fromName(cursor.getString(0)), cursor.getString(1), cursor.getString(2));
        }
    }

    public Mood getMood(String day) {
        DemoSession.Entry entry = getEntry(day);
        return entry == null ? null : entry.mood;
    }

    public List<String> photoDays() {
        List<String> days = new ArrayList<>();
        try (Cursor cursor = getReadableDatabase().query(TABLE, new String[]{"day"},
                "photo_uri IS NOT NULL", null, null, null, "day DESC")) {
            while (cursor.moveToNext()) days.add(cursor.getString(0));
        }
        return days;
    }
}
