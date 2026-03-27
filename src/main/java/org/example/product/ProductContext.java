package org.example.product;

import org.example.InitContext;
import org.example.InitContextBuilder;

public class ProductContext implements InitContext {
    private final String productName;
    private final double price;

    private ProductContext(ProductContextBuilder builder) {
        this.productName = builder.productName;
        this.price = builder.price;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public static class ProductContextBuilder extends InitContextBuilder<ProductContext, ProductContextBuilder> {
        private String productName;
        private double price;

        public ProductContextBuilder productName(String productName) {
            this.productName = productName;
            return self();
        }

        public ProductContextBuilder price(double price) {
            this.price = price;
            return self();
        }

        @Override
        public ProductContext build() {
            return new ProductContext(this);
        }

        @Override
        protected ProductContextBuilder self() {
            return this;
        }
    }
}
