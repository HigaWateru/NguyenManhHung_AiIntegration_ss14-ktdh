package demo.ktdh.service;

import demo.ktdh.dto.ai.InventoryResponse;
import demo.ktdh.dto.product.ProductRequest;
import demo.ktdh.dto.product.ProductResponse;
import demo.ktdh.entity.Product;
import demo.ktdh.exception.ResourceNotFoundException;
import demo.ktdh.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service @RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repository;

    @Transactional(readOnly = true)
    public List<ProductResponse> findAll() { return repository.findAll().stream().map(ProductResponse::from).toList(); }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) { return ProductResponse.from(get(id)); }

    @Transactional
    public ProductResponse create(ProductRequest request) { return ProductResponse.from(repository.save(toEntity(request))); }

    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = get(id);
        product.setName(request.name()); product.setDescription(request.description());
        product.setPrice(request.price()); product.setStockQuantity(request.stockQuantity()); product.setCategory(request.category());
        return ProductResponse.from(repository.save(product));
    }

    @Transactional
    public void delete(Long id) { repository.delete(get(id)); }

    @Transactional(readOnly = true)
    public InventoryResponse checkInventory(String productName) {
        Product product = repository.findByNameContainingIgnoreCase(productName).stream().findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + productName));
        return new InventoryResponse(product.getName(), product.getStockQuantity(), product.getStockQuantity() > 0);
    }

    private Product get(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id)); }
    private Product toEntity(ProductRequest request) { return Product.builder().name(request.name()).description(request.description())
            .price(request.price()).stockQuantity(request.stockQuantity()).category(request.category()).build(); }
}
