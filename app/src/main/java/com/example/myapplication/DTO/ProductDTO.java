package com.example.myapplication.DTO;

public class ProductDTO {
    private int id;
    private String name;
    private int price;
    private int id_cat;
    private String catName; // Tên danh mục (JOIN)

    public ProductDTO() {}

    public ProductDTO(String name, int price, int id_cat) {
        this.name = name;
        this.price = price;
        this.id_cat = id_cat;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public int getId_cat() { return id_cat; }
    public void setId_cat(int id_cat) { this.id_cat = id_cat; }

    public String getCatName() { return catName; }
    public void setCatName(String catName) { this.catName = catName; }
}
