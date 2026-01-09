package com.example.kopi;

public class CoffeeModel {

    int image;
    String name, desc, price, category;

    // TAMBAHAN
    int qty = 1;

    public CoffeeModel(int image, String name, String desc, String price, String category) {
        this.image = image;
        this.name = name;
        this.desc = desc;
        this.price = price;
        this.category = category;
    }

    public int getImage() {
        return image;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public String getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }


    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
}
