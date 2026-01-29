package example.demoapp.controller;
import example.demoapp.service.ProductService;
import example.demoapp.model.Product;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController; 
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import java.util.*;
@RestController
@RequestMapping("/products")  // Base path for all endpoints
public class ProductController {

    @Autowired
    private ProductService service;

    // GET all products
    @GetMapping
    public List<Product> getProducts() {
        return service.getProducts();
    }

    // GET product by ID
    @GetMapping("/{prodId}")
    public Product getProductById(@PathVariable int prodId) {
        return service.getProductById(prodId);
    }

    // POST new product (expects JSON)
    @PostMapping
    public Product addProducts(@RequestBody Product p) {
        return service.addProducts(p);
    }

    // PUT update product by ID
    @PutMapping("/{prodId}")
    public List<Product> updateProduct(@PathVariable int prodId, @RequestBody Product p) {
        return service.updateProduct(prodId, p);
    }

    // DELETE product by ID
    @DeleteMapping("/{prodId}")
    public void deleteProduct(@PathVariable int prodId) {
        service.deleteProduct(prodId);
    }
}
