package com.a0iupbtort2tt3o2.timeblocks.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.a0iupbtort2tt3o2.timeblocks.model.TimeBlock;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "TimeBlocks.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_BLOCKS = "time_blocks";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_TITLE = "title";
    private static final String COLUMN_START_TIME = "start_time";
    private static final String COLUMN_END_TIME = "end_time";
    private static final String COLUMN_CATEGORY = "category";
    private static final String COLUMN_IS_COMPLETED = "is_completed";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_BLOCKS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_TITLE + " TEXT,"
                + COLUMN_START_TIME + " TEXT,"
                + COLUMN_END_TIME + " TEXT,"
                + COLUMN_CATEGORY + " TEXT,"
                + COLUMN_IS_COMPLETED + " INTEGER DEFAULT 0"
                + ")";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BLOCKS);
        onCreate(db);
    }

    public long addBlock(TimeBlock block) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, block.getTitle());
        values.put(COLUMN_START_TIME, block.getStartTime());
        values.put(COLUMN_END_TIME, block.getEndTime());
        values.put(COLUMN_CATEGORY, block.getCategory());
        values.put(COLUMN_IS_COMPLETED, block.isCompleted() ? 1 : 0);
        return db.insert(TABLE_BLOCKS, null, values);
    }

    public List<TimeBlock> getAllBlocks() {
        List<TimeBlock> blocks = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_BLOCKS, null, null, null, null, null, COLUMN_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                TimeBlock block = new TimeBlock(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_START_TIME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_END_TIME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY))
                );
                block.setCompleted(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_COMPLETED)) == 1);
                blocks.add(block);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return blocks;
    }

    public void deleteAllBlocks() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_BLOCKS, null, null);
    }
}
