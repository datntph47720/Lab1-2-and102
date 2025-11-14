package com.example.myapplication.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

import com.example.myapplication.DTO.ProductDTO;
import com.example.myapplication.DbHelper.MyDbHelper;

public class ProductDAO {
    private MyDbHelper dbHelper;
    private SQLiteDatabase db;

    public ProductDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    // Thêm
    public long add(ProductDTO p) {
        ContentValues values = new ContentValues();
        values.put("name", p.getName());
        values.put("price", p.getPrice());
        values.put("id_cat", p.getId_cat());
        return db.insert("tb_product", null, values);
    }

    // Sửa
    public boolean update(ProductDTO p) {
        ContentValues values = new ContentValues();
        values.put("name", p.getName());
        values.put("price", p.getPrice());
        values.put("id_cat", p.getId_cat());
        String[] where = { String.valueOf(p.getId()) };
        return db.update("tb_product", values, "id = ?", where) > 0;
    }

    // Xóa
    public boolean delete(ProductDTO p) {
        String[] where = { String.valueOf(p.getId()) };
        return db.delete("tb_product", "id = ?", where) > 0;
    }

    // Lấy danh sách + JOIN
    public ArrayList<ProductDTO> getList() {
        ArrayList<ProductDTO> list = new ArrayList<>();
        String sql = "SELECT p.id, p.name, p.price, p.id_cat, c.name " +
                "FROM tb_product p " +
                "LEFT JOIN tb_cat c ON p.id_cat = c.id " +
                "ORDER BY p.id DESC";

        Cursor c = db.rawQuery(sql, null);
        if (c != null && c.moveToFirst()) {
            do {
                ProductDTO p = new ProductDTO();
                p.setId(c.getInt(0));
                p.setName(c.getString(1));
                p.setPrice(c.getInt(2));
                p.setId_cat(c.getInt(3));
                p.setCatName(c.getString(4));
                list.add(p);
            } while (c.moveToNext());
            c.close();
        }
        return list;
    }
}
