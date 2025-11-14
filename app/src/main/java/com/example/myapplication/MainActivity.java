package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

import com.example.myapplication.Adapter.ProductAdapter;
import com.example.myapplication.DAO.CatDAO;
import com.example.myapplication.DAO.ProductDAO;
import com.example.myapplication.DTO.CatDTO;
import com.example.myapplication.DTO.ProductDTO;

public class MainActivity extends AppCompatActivity {

    private ProductDAO productDAO;
    private CatDAO catDAO;
    private ArrayList<ProductDTO> listProduct;
    private ArrayList<CatDTO> listCat;
    private ProductAdapter adapter;
    private ListView lvProduct;
    private Spinner spinnerCat;
    private EditText edName, edPrice;
    private Button btnAdd, btnUpdate, btnDelete;
    private ProductDTO currentProduct = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ
        lvProduct = findViewById(R.id.lv_product);
        spinnerCat = findViewById(R.id.spinner_cat);
        edName = findViewById(R.id.ed_name);
        edPrice = findViewById(R.id.ed_price);
        btnAdd = findViewById(R.id.btn_add);
        btnUpdate = findViewById(R.id.btn_update);
        btnDelete = findViewById(R.id.btn_delete);

        // Khởi tạo DAO
        productDAO = new ProductDAO(this);
        catDAO = new CatDAO(this);

        // Load danh mục vào Spinner
        loadSpinner();

        // Load danh sách sản phẩm
        refreshList();

        // === SỰ KIỆN ===
        lvProduct.setOnItemLongClickListener((parent, view, pos, id) -> {
            currentProduct = listProduct.get(pos);
            edName.setText(currentProduct.getName());
            edPrice.setText(String.valueOf(currentProduct.getPrice()));

            // Chọn đúng danh mục
            for (int i = 0; i < listCat.size(); i++) {
                if (listCat.get(i).getId() == currentProduct.getId_cat()) {
                    spinnerCat.setSelection(i);
                    break;
                }
            }
            return true;
        });

        btnAdd.setOnClickListener(v -> addProduct());
        btnUpdate.setOnClickListener(v -> updateProduct());
        btnDelete.setOnClickListener(v -> deleteProduct());
    }

    private void loadSpinner() {
        listCat = catDAO.getList();
        ArrayAdapter<CatDTO> spinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, listCat);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCat.setAdapter(spinnerAdapter);
    }

    private void refreshList() {
        listProduct = productDAO.getList();
        adapter = new ProductAdapter(this, listProduct);
        lvProduct.setAdapter(adapter);
    }

    private void addProduct() {
        String name = edName.getText().toString().trim();
        String priceStr = edPrice.getText().toString().trim();
        if (name.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, "Nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
            return;
        }
        int price = Integer.parseInt(priceStr);
        CatDTO cat = (CatDTO) spinnerCat.getSelectedItem();

        ProductDTO p = new ProductDTO(name, price, cat.getId());
        if (productDAO.add(p) > 0) {
            clearForm();
            refreshList();
            Toast.makeText(this, "Thêm thành công!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Lỗi: Tên bị trùng!", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateProduct() {
        if (currentProduct == null) {
            Toast.makeText(this, "Chọn sản phẩm để sửa!", Toast.LENGTH_SHORT).show();
            return;
        }
        String name = edName.getText().toString().trim();
        String priceStr = edPrice.getText().toString().trim();
        if (name.isEmpty() || priceStr.isEmpty()) return;

        currentProduct.setName(name);
        currentProduct.setPrice(Integer.parseInt(priceStr));
        CatDTO cat = (CatDTO) spinnerCat.getSelectedItem();
        currentProduct.setId_cat(cat.getId());

        if (productDAO.update(currentProduct)) {
            clearForm();
            refreshList();
            Toast.makeText(this, "Sửa thành công!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Lỗi sửa!", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteProduct() {
        if (currentProduct == null) {
            Toast.makeText(this, "Chọn sản phẩm để xóa!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (productDAO.delete(currentProduct)) {
            clearForm();
            refreshList();
            Toast.makeText(this, "Xóa thành công!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Lỗi xóa!", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearForm() {
        currentProduct = null;
        edName.setText("");
        edPrice.setText("");
        spinnerCat.setSelection(0);
    }
}