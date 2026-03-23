package com.example.demo.response;

import com.example.demo.entity.Product;
import lombok.Data;

@Data
public class ProductVO {
    private Long id;
    private String name;
    private String category;
    private String price;
    private Integer stock;
    private String description;
    private String imageUrl;
    private Integer status;

    public static ProductVO fromEntity(Product product) {
        ProductVO vo = new ProductVO();
        vo.setId(product.getId());
        vo.setName(product.getName());
        vo.setCategory(product.getCategory());
        vo.setPrice(product.getPrice() != null ? product.getPrice().toString() : null);
        vo.setStock(product.getStock());
        vo.setDescription(product.getDescription());
        vo.setImageUrl(product.getImageUrl());
        vo.setStatus(product.getStatus());
        return vo;
    }
}
