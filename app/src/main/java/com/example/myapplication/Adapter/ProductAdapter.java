package com.example.myapplication.Adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

import com.example.myapplication.DTO.ProductDTO;
import com.example.myapplication.R;

public class ProductAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<ProductDTO> list;

    public ProductAdapter(Context context, ArrayList<ProductDTO> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() { return list.size(); }

    @Override
    public Object getItem(int i) { return list.get(i); }

    @Override
    public long getItemId(int i) { return list.get(i).getId(); }

    @Override
    public View getView(int i, View view, ViewGroup parent) {
        if (view == null) {
            LayoutInflater inflater = ((Activity) context).getLayoutInflater();
            view = inflater.inflate(R.layout.row_list_product, parent, false);
        }

        ProductDTO p = list.get(i);

        TextView tvId = view.findViewById(R.id.tv_id);
        TextView tvName = view.findViewById(R.id.tv_name);
        TextView tvPrice = view.findViewById(R.id.tv_price);
        TextView tvCat = view.findViewById(R.id.tv_cat);

        tvId.setText(String.valueOf(p.getId()));
        tvName.setText(p.getName());

        // Định dạng tiền
        NumberFormat fmt = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        tvPrice.setText(fmt.format(p.getPrice()));

        tvCat.setText("Danh mục: " + p.getCatName());

        return view;
    }
}