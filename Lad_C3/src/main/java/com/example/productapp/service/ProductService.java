package com.example.productapp.service;

import com.example.productapp.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1, "Laptop", 15000000));
        products.add(new Product(2, "Mouse", 250000));
    }

    // Lấy tất cả sản phẩm
    public List<Product> getAllProducts() {
        return products;
    }

    // Yêu cầu 2: Tìm kiếm sản phẩm theo tên
    public List<Product> searchByName(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return products;
        }
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Thêm sản phẩm mới
    public void addProduct(Product product) {
        product.setId(products.size() + 1);
        products.add(product);
    }

    // Tìm sản phẩm theo ID
    public Product getProductById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Yêu cầu 1: Xóa sản phẩm
    public void deleteProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }
}