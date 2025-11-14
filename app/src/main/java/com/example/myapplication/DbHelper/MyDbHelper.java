package com.example.myapplication.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class MyDbHelper extends SQLiteOpenHelper {

    public MyDbHelper(Context context) {
        super(context, "QLBH.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng tb_cat
        String sql_cat = "CREATE TABLE tb_cat ( id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT UNIQUE NOT NULL )";
        db.execSQL(sql_cat);

        // Tạo bảng tb_product
        String sql_tb_product = "CREATE TABLE tb_product ( " +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT UNIQUE NOT NULL, " +
                "price INTEGER DEFAULT (0), " +
                "id_cat INTEGER, " +
                "FOREIGN KEY(id_cat) REFERENCES tb_cat(id) );";

// Hoặc nếu bạn muốn giữ lại tên ràng buộc (CONSTRAINT):
        String sql_tb_product_with_constraint_name = "CREATE TABLE tb_product ( " +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT UNIQUE NOT NULL, " +
                "price INTEGER DEFAULT (0), " +
                "id_cat INTEGER, " +
                "CONSTRAINT fk_cat_product FOREIGN KEY(id_cat) REFERENCES tb_cat(id) );";

        db.execSQL(sql_tb_product); // hoặc sql_tb_product_with_constraint_name

        // === DỮ LIỆU MẪU ===
        db.execSQL("INSERT INTO tb_cat (name) VALUES ('Samsung')");
        db.execSQL("INSERT INTO tb_cat (name) VALUES ('iPhone')");
        db.execSQL("INSERT INTO tb_cat (name) VALUES ('Xiaomi')");

        db.execSQL("INSERT INTO tb_product (name, price, id_cat) VALUES ('Galaxy S24', 25000000, 1)");
        db.execSQL("INSERT INTO tb_product (name, price, id_cat) VALUES ('iPhone 15 Pro', 30000000, 2)");
        db.execSQL("INSERT INTO tb_product (name, price, id_cat) VALUES ('Redmi Note 13', 6000000, 3)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (newVersion > oldVersion) {
            db.execSQL("DROP TABLE IF EXISTS tb_product");
            db.execSQL("DROP TABLE IF EXISTS tb_cat");
            onCreate(db);
        }
    }
}
