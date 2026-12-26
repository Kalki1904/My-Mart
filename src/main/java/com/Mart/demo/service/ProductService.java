package com.Mart.demo.service;
import com.Mart.demo.model.Product;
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

    public Product getProduct(@PathVariable int id){
        return productrepo.findById(id).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile image) throws IOException {

        //This saves the image
        product.setImagename(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImage(image.getBytes());

        return productrepo.save(product);
    }
    @Transactional
    public Product updateProduct(int id, Product product, MultipartFile image) throws IOException {

        product.setImagename(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImage(image.getBytes());
        Product oldProduct = getProduct(id);
        oldProduct = productrepo.save(product);
        return oldProduct;
    }

    public void deleteProduct(int id) {
        productrepo.deleteById(id);
    }

    public Product lockProduct(int id){
        return productrepo.findIdlock(id);
    }

}
