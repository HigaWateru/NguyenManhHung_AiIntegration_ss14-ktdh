package demo.ktdh.tool;

import demo.ktdh.dto.ai.InventoryResponse;
import demo.ktdh.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component @RequiredArgsConstructor @Slf4j
public class ProductTool {
    private final ProductService productService;

    @Tool(description = "Check current database inventory for a flower or gift product. Use only for stock, availability, or quantity questions. Do not use for care instructions, return policy, or gift wrapping guidance.")
    public InventoryResponse checkInventory(String productName) {
        log.info("Checking inventory for product: {}", productName);
        InventoryResponse result = productService.checkInventory(productName);
        log.info("Inventory result for {}: {}", result.productName(), result.stockQuantity());
        return result;
    }
}
