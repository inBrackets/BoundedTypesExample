package org.example;

import org.example.product.ProductContext;
import org.example.user.UserContext;

public class Main {
    public static void main(String[] args) {
        UserContext user = new UserContext.UserContextBuilder()
            .username("john_doe")
            .email("john@example.com")
            .build();

        ProductContext product = new ProductContext.ProductContextBuilder()
            .productName("Laptop")
            .price(1299.99)
            .build();

        System.out.println("User: " + user.getUsername() + ", Email: " + user.getEmail());
        System.out.println("Product: " + product.getProductName() + ", Price: " + product.getPrice());
    }
}

