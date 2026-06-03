package spring_boot.session18ex02.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import spring_boot.session18ex02.model.entity.Product;
import spring_boot.session18ex02.service.impl.ProductServiceImpl;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductServiceImpl productServiceImpl;

    @GetMapping
    public List<Product> findAll() {
        return productServiceImpl.getAllProducts();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public Product createProduct(@RequestBody Product product) {
        return productServiceImpl.createProduct(product);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return productServiceImpl.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String deleteProduct(@PathVariable Long id) {
        productServiceImpl.deleteProduct(id);
        return "Product xóa thành công";
    }
}
