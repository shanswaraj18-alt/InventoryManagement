package com.shopsphere.controller;
import org.springframework.http.ResponseEntity;
import com.shopsphere.entity.Product;
import com.shopsphere.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.shopsphere.dto.CreateProductRequest;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }
    @GetMapping("/{id}")
public ResponseEntity<Product> getProductById(@PathVariable Long id) {
    return productService.getProductById(id)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
}
    @PostMapping
    public Product addProduct(
        @Valid @RequestBody CreateProductRequest request) {
    Product product = new Product();
    product.setName(request.getName());
    product.setDescription(request.getDescription());
    product.setPrice(request.getPrice());
    product.setStock(request.getStock());
    return productService.saveProduct(product);
}
    @PutMapping("/{id}")
public Product updateProduct(@PathVariable Long id,
                             @RequestBody Product product) {
    return productService.updateProduct(id, product);
}
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
    @GetMapping("/{id}/stock")
public ResponseEntity<Integer> getProductStock(
        @PathVariable Long id) {

    return productService.getProductById(id)
            .map(product -> ResponseEntity.ok(product.getStock()))
            .orElseGet(() -> ResponseEntity.notFound().build());
}
}
