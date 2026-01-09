package com.example.kopi;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    public static List<CoffeeModel> cartList = new ArrayList<>();
    public static void addToCart(CoffeeModel coffee) {
        cartList.add(coffee);
    }
    public static List<CoffeeModel> getCart() {
        return cartList;
    }
    public static void clearCart() {
        cartList.clear();
    }
}
