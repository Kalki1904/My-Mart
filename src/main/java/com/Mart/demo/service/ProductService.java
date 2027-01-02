package com.Mart.demo.service;
import com.Mart.demo.model.Product;
import com.Mart.demo.model.dto.productDto.ProductCreate;
import com.Mart.demo.repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productrepo;

    public List<Product> getAllProduct() {
        return productrepo.findAll().stream().filter(Product::isProductAvailable).toList();
    }


    public Product getProduct(@PathVariable int id){
        return productrepo.findById(id).orElse(null);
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
    public void deleteProduct(int id) {
        Product deltedProduct = productrepo.findIdlock(id);
        try {
            if(deltedProduct==null)throw new NullPointerException("");
            deltedProduct.setProductAvailable(false); // Tells That this product is no longer available
        } catch (NullPointerException e) {
            throw new RuntimeException(e);
        }

    }
    @Transactional
    public Product lockProduct(int id){
        return productrepo.findIdlock(id);
    }

}
