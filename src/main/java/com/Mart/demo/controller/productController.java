package com.Mart.demo.controller;
import com.Mart.demo.model.Delivery;
import com.Mart.demo.model.Product;
import com.Mart.demo.model.User;
import com.Mart.demo.model.dto.DeliveryResponse;
import com.Mart.demo.model.dto.ProductCreate;
import com.Mart.demo.model.dto.UserInfo;
import com.Mart.demo.service.DeliveryService;
import com.Mart.demo.service.ProductService;
import com.Mart.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173") // Allows different ports and domain access the backend
public class productController {
    @Autowired
    private ProductService productService;

    @Autowired
    private DeliveryService deliveryService;

    @Autowired
    private UserService userService;

    @GetMapping("/products")
    public List<Product> getProducts(){
        return productService.getAllProduct();

    }
//    //if you want to send status code also
//    public RequestEntity<List<Product>> getProduct(){
//        return new RequestEntity<>(ProductService.getAllProduct(), HttpStatus.ACCEPTED);
//    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id){
        Product prod  = productService.getProduct(id);
        if(prod != null)
            return ResponseEntity.ok(prod);
        else
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart ProductCreate product, @RequestPart MultipartFile imageFile){
        Product savedproduct = null;
        try{
            savedproduct =productService.addProduct(product,imageFile);
            return new ResponseEntity<>(savedproduct,HttpStatus.CREATED);
        }catch(IOException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("product/{productId}/image")
    public ResponseEntity<byte[]> productImage(@PathVariable int productId){
        try{
            Product product = productService.getProduct(productId);
            return new ResponseEntity<>(product.getImage(),HttpStatus.OK);
        }catch (NullPointerException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id ,@RequestPart Product product, @RequestPart MultipartFile imageFile ){
        Product updatedProduct = null;
        try{
            updatedProduct = productService.updateProduct(id,product,imageFile);
            return new ResponseEntity<>("Updated",HttpStatus.OK);
        }catch(IOException e){
            return new ResponseEntity<>("Not Updates",HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deletedProduct(@PathVariable int id){
        Product deltedProduct = productService.getProduct(id);
        if(deltedProduct!=null){
            productService.deleteProduct(deltedProduct);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Not Deleted",HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/checkout/{pid}/{uid}")
    public ResponseEntity<DeliveryResponse> checkOut(@PathVariable int pid, @PathVariable int uid){
        try{
            User user = userService.getUser(uid);
            if(user==null)throw new Exception();
            DeliveryResponse del = deliveryService.newDelivery(pid,user);
            if(del==null)throw new Exception();
            return new ResponseEntity<>(del,HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}

