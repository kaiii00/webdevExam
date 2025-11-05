package WBexam.kai.service;
import WBexam.kai.dto.ProductDTO;
import WBexam.kai.exception.ResourceNotFoundException;
import WBexam.kai.model.Product;
import WBexam.kai.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    // Constructor injection of the repository
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Find all products
    public List<Product> findAll() {
        return repository.findAll();
    }

    // Find product by ID
    public Product findById(int id) {
        return repository.findById(id).orElse(null);
    }

    // Save a new product
    public Product save(ProductDTO productDTO) {
        Product newProduct = new Product();
        newProduct.setName(productDTO.getName());
        newProduct.setDescription(productDTO.getDescription());
        newProduct.setStock(productDTO.getStock());
        newProduct.setUnit(productDTO.getUnit());
        newProduct.setPrice(productDTO.getPrice());
        return repository.save(newProduct);
    }

    // Update an existing product
    public Product updateProduct(Product product, ProductDTO productDTO) {
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setStock(productDTO.getStock());
        product.setUnit(productDTO.getUnit());
        product.setPrice(productDTO.getPrice());
        return repository.save(product);
    }

    // Delete product by ID
    public void deleteProduct(int id) {
        repository.deleteById(id);
    }
}
