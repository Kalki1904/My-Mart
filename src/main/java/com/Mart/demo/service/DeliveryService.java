package com.Mart.demo.service;

import com.Mart.demo.model.Delivery;
import com.Mart.demo.model.Product;
import com.Mart.demo.repo.DeliveryRepo;
import com.Mart.demo.repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

@Service
public class DeliveryService {

    @Autowired
    DeliveryRepo deliveryRepo;

    @Autowired
    ProductRepo productRepo;

    @Autowired
    ProductService productService;

    @Transactional
    public Delivery newDelivery(@PathVariable int pid ){
       try{
           Product product = productService.lockProduct(pid);
           if(product.getStockQuantity()==0)throw new Exception();
           Delivery del = new Delivery();
           del.setProduct(product);
           product.setStockQuantity(product.getStockQuantity()-1);
           deliveryRepo.save(del);
           return del;
       }catch (Exception e){
           throw new  RuntimeException(e);
       }

    }

}
