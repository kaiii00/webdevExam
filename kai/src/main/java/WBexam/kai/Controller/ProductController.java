package WBexam.kai.Controller;

import WBexam.kai.dto.ProductDTO;
import WBexam.kai.model.Product;
import WBexam.kai.repository.ProductRepository;
import WBexam.kai.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    private final ProductService productService;

    // Constructor injection for ProductService
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Endpoint to get all products
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.findAll();
    }

    // Endpoint to create a new product
    @PostMapping("/products")
    public Product newProduct(@Valid @RequestBody ProductDTO product) {
        return productService.save(product);
    }

    // Endpoint to update an existing product by ID
    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable int id, @Valid @RequestBody ProductDTO product) {
        Product existingProduct = productService.findById(id);
        if (existingProduct == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product with ID " + id + " not found.");
        }
        return productService.updateProduct(existingProduct, product);
    }

    // Endpoint to delete a product by ID
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable int id) {
        if (productService.findById(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product with ID " + id + " not found.");
        }
        productService.deleteProduct(id);
    }
}
