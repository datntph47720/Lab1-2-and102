package com.example.myapplication.DAO;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

import com.example.myapplication.DTO.CatDTO;
import com.example.myapplication.DbHelper.MyDbHelper;

public class CatDAO {
    private MyDbHelper dbHelper;
    private SQLiteDatabase db;

    public CatDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public ArrayList<CatDTO> getList() {
        ArrayList<CatDTO> list = new ArrayList<>();
        String sql = "SELECT id, name FROM tb_cat ORDER BY name";
        Cursor c = db.rawQuery(sql, null);

        if (c != null && c.moveToFirst()) {
            do {
                CatDTO cat = new CatDTO();
                cat.setId(c.getInt(0));
                cat.setName(c.getString(1));
                list.add(cat);
            } while (c.moveToNext());
            c.close();
        }
        return list;
    }
}
