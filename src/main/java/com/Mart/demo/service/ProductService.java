package com.Mart.demo.service;
import com.Mart.demo.model.Product;
import com.Mart.demo.model.dto.ProductCreate;
import com.Mart.demo.repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productrepo;

    public List<Product> getAllProduct() {
        return productrepo.findAll();
    }

    @Transactional
    public Product getProduct(@PathVariable int id){
        return productrepo.findIdlock(id);
    }

    public Product addProduct(ProductCreate productNew, MultipartFile image) throws IOException {

        Product product = new Product();

        product.setName(productNew.name());
        product.setDescription(productNew.description());
        product.setBrand(productNew.brand());
        product.setPrice(productNew.price());
        product.setCategory(productNew.Category());
        product.setReleaseDate(productNew.releaseDate());
        product.setProductAvailable(productNew.productAvailable());
        product.setStockQuantity(productNew.stockQuantity());

        //This saves the image
        product.setImagename(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImage(image.getBytes());

        return productrepo.save(product);
    }
    @Transactional
    public Product updateProduct(int id, Product product, MultipartFile image) throws IOException {
        Product existing = productrepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        existing.setName(product.getName());
        existing.setBrand(product.getBrand());
        existing.setPrice(product.getPrice());
        existing.setDescription(product.getDescription());
        existing.setCategory(product.getCategory());
        existing.setStockQuantity(product.getStockQuantity());

        existing.setImagename(image.getOriginalFilename());
        existing.setImageType(image.getContentType());
        existing.setImage(image.getBytes());

        return productrepo.save(existing);
    }
    @Transactional
    public void deleteProduct(Product deltedProduct) {
        deltedProduct.setProductAvailable(false); // Tells That this product is no longer available
    }
    @Transactional
    public Product lockProduct(int id){
        return productrepo.findIdlock(id);
    }

}
