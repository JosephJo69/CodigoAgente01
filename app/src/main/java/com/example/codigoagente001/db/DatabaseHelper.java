package com.example.codigoagente001.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "shopping_list.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_SHOPPING = "shopping_items";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_PRODUCT_NAME = "product_name";
    public static final String COLUMN_STATUS = "status";
    public static final String COLUMN_DATE = "date";

    private static final String CREATE_TABLE_SHOPPING =
            "CREATE TABLE " + TABLE_SHOPPING + "(" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_PRODUCT_NAME + " TEXT NOT NULL, " +
                    COLUMN_STATUS + " TEXT NOT NULL, " +
                    COLUMN_DATE + " TEXT NOT NULL)";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_SHOPPING);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SHOPPING);
        onCreate(db);
    }

    // Insertar un nuevo item
    public long insertItem(ShoppingItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PRODUCT_NAME, item.getProductName());
        values.put(COLUMN_STATUS, item.getStatus());
        values.put(COLUMN_DATE, item.getDate());
        return db.insert(TABLE_SHOPPING, null, values);
    }

    // Actualizar un item
    public int updateItem(ShoppingItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PRODUCT_NAME, item.getProductName());
        values.put(COLUMN_STATUS, item.getStatus());
        values.put(COLUMN_DATE, item.getDate());
        return db.update(TABLE_SHOPPING, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(item.getId())});
    }

    // Eliminar un item
    public void deleteItem(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_SHOPPING, COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)});
    }

    // Obtener todos los items
    public List<ShoppingItem> getAllItems() {
        List<ShoppingItem> items = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SHOPPING + " ORDER BY " + COLUMN_DATE + " DESC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                ShoppingItem item = new ShoppingItem();
                item.setId(cursor.getLong(cursor.getColumnIndex(COLUMN_ID)));
                item.setProductName(cursor.getString(cursor.getColumnIndex(COLUMN_PRODUCT_NAME)));
                item.setStatus(cursor.getString(cursor.getColumnIndex(COLUMN_STATUS)));
                item.setDate(cursor.getString(cursor.getColumnIndex(COLUMN_DATE)));
                items.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return items;
    }

    // Obtener items filtrados por estado
    public List<ShoppingItem> getItemsByStatus(String status) {
        List<ShoppingItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_SHOPPING, null,
                COLUMN_STATUS + " = ?", new String[]{status},
                null, null, COLUMN_DATE + " DESC");

        if (cursor.moveToFirst()) {
            do {
                ShoppingItem item = new ShoppingItem();
                item.setId(cursor.getLong(cursor.getColumnIndex(COLUMN_ID)));
                item.setProductName(cursor.getString(cursor.getColumnIndex(COLUMN_PRODUCT_NAME)));
                item.setStatus(cursor.getString(cursor.getColumnIndex(COLUMN_STATUS)));
                item.setDate(cursor.getString(cursor.getColumnIndex(COLUMN_DATE)));
                items.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return items;
    }

    // Obtener items por fecha
    public List<ShoppingItem> getItemsByDate(String date) {
        List<ShoppingItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_SHOPPING, null,
                COLUMN_DATE + " LIKE ?", new String[]{date + "%"},
                null, null, COLUMN_DATE + " DESC");

        if (cursor.moveToFirst()) {
            do {
                ShoppingItem item = new ShoppingItem();
                item.setId(cursor.getLong(cursor.getColumnIndex(COLUMN_ID)));
                item.setProductName(cursor.getString(cursor.getColumnIndex(COLUMN_PRODUCT_NAME)));
                item.setStatus(cursor.getString(cursor.getColumnIndex(COLUMN_STATUS)));
                item.setDate(cursor.getString(cursor.getColumnIndex(COLUMN_DATE)));
                items.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return items;
    }

    // Obtener items filtrados por estado y fecha
    public List<ShoppingItem> getItemsByStatusAndDate(String status, String date) {
        List<ShoppingItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_SHOPPING, null,
                COLUMN_STATUS + " = ? AND " + COLUMN_DATE + " LIKE ?",
                new String[]{status, date + "%"},
                null, null, COLUMN_DATE + " DESC");

        if (cursor.moveToFirst()) {
            do {
                ShoppingItem item = new ShoppingItem();
                item.setId(cursor.getLong(cursor.getColumnIndex(COLUMN_ID)));
                item.setProductName(cursor.getString(cursor.getColumnIndex(COLUMN_PRODUCT_NAME)));
                item.setStatus(cursor.getString(cursor.getColumnIndex(COLUMN_STATUS)));
                item.setDate(cursor.getString(cursor.getColumnIndex(COLUMN_DATE)));
                items.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return items;
    }
}
