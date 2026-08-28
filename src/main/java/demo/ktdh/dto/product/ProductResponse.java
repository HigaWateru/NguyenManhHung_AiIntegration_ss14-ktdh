package demo.ktdh.dto.product;

import demo.ktdh.entity.Product;

import java.math.BigDecimal;

public record ProductResponse(Long id, String name, String description, BigDecimal price,
                               Integer stockQuantity, String category) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getDescription(),
                product.getPrice(), product.getStockQuantity(), product.getCategory());
    }
}
