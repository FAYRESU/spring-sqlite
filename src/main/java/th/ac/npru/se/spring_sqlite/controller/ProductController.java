package th.ac.npru.se.spring_sqlite.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import th.ac.npru.se.spring_sqlite.model.Product;
import th.ac.npru.se.spring_sqlite.service.ProductService;

@RestController // ระบุว่าเป็น REST Controller
@RequestMapping("/api/products") // กำหนด Path เริ่มต้นสำหรับทุก Endpoint ในคลาสนี้
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET /api/products -> ดึงสินค้าทั้งหมด
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // GET /api/products/{id} -> ดึงสินค้าตาม ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok) // ถ้าเจอ ส่ง 200 OK
                .orElse(ResponseEntity.notFound().build()); // ถ้าไม่เจอ ส่ง 404 Not Found
    }

    // POST /api/products -> สร้างสินค้าใหม่
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // กำหนดให้ส่ง Status 201 Created เมื่อสำเร็จ
    public void createProduct(@RequestBody Product product) {
        productService.createProduct(product);
    }

    // PUT /api/products/{id} -> อัพเดทสินค้า
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateProduct(@PathVariable Integer id, @RequestBody Product product) {
        if (productService.updateProduct(id, product)) {
            return ResponseEntity.ok().build(); // ถ้าอัพเดทสำเร็จ ส่ง 200 OK
        }
        return ResponseEntity.notFound().build(); // ถ้าไม่เจอ ID ส่ง 404 Not Found
    }

    // DELETE /api/products/{id} -> ลบสินค้า
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Integer id) {
        if (productService.deleteProduct(id)) {
            return ResponseEntity.noContent().build(); // ถ้าลบสำเร็จ ส่ง 204 No Content
        }
        return ResponseEntity.notFound().build(); // ถ้าไม่เจอ ID ส่ง 404 Not Found
    }
}
