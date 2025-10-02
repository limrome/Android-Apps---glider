package com.example.praktika9;


import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.Context;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "tasks.db";
    private static final int DATABASE_VERSION = 2;
    private static final String TABLE_TASKS = "tasks";
    private static final String KEY_ID = "id";
    private static final String KEY_TITLE = "title";
    private static final String KEY_DEADLINE = "deadline";
    private static final String KEY_CATEGORY = "category";
    private static final String KEY_IS_COMPLETED = "isCompleted";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TASKS_TABLE = "CREATE TABLE " + TABLE_TASKS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + KEY_TITLE + " TEXT, "
                + KEY_DEADLINE + " TEXT, "
                + KEY_CATEGORY + " TEXT, "
                + KEY_IS_COMPLETED + " INTEGER DEFAULT 0)";
        db.execSQL(CREATE_TASKS_TABLE);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // Добавляем новый столбец isCompleted, если он еще не существует
            db.execSQL("ALTER TABLE " + TABLE_TASKS + " ADD COLUMN " + KEY_IS_COMPLETED + " INTEGER DEFAULT 0");
        }
    }

    public void updateTask(Task task) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(KEY_TITLE, task.getTitle());
        values.put(KEY_DEADLINE, task.getDeadline());
        values.put(KEY_CATEGORY, task.getCategory());
        values.put(KEY_IS_COMPLETED, task.isCompleted() ? 1 : 0);

        // Обновляем запись по ID задачи
        db.update(TABLE_TASKS, values, KEY_ID + " = ?", new String[]{String.valueOf(task.getId())});
        db.close();
    }

    public void addTask(String title, String deadline, String category) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_TITLE, title);
        values.put(KEY_DEADLINE, deadline);
        values.put(KEY_CATEGORY, category);
        values.put(KEY_IS_COMPLETED, 0);  // Задача по умолчанию не завершена
        db.insert(TABLE_TASKS, null, values);
        db.close();
    }

    public List<Task> getAllTasks() {
        List<Task> taskList = new ArrayList<>();
        String query = "SELECT * FROM " + TABLE_TASKS;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, null);
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(KEY_TITLE));
                String deadline = cursor.getString(cursor.getColumnIndexOrThrow(KEY_DEADLINE));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(KEY_CATEGORY));
                boolean isCompleted = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_IS_COMPLETED)) > 0;
                taskList.add(new Task(id, title, deadline, category, isCompleted));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return taskList;
    }

    public void updateTask(int id, String title, String deadline, String category, boolean isCompleted) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_TITLE, title);
        values.put(KEY_DEADLINE, deadline);
        values.put(KEY_CATEGORY, category);
        values.put(KEY_IS_COMPLETED, isCompleted ? 1 : 0);
        db.update(TABLE_TASKS, values, KEY_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }
}
