package com.Mart.demo.service;

import com.Mart.demo.model.Delivery;
import com.Mart.demo.model.Product;
import com.Mart.demo.model.User;
import com.Mart.demo.model.dto.DeliveryResponse;
import com.Mart.demo.model.dto.UserInfo;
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
    public DeliveryResponse newDelivery(@PathVariable int pid , User user ){
       try{
           Product product = productService.lockProduct(pid);
       if(product.getStockQuantity()<=0 || !product.isProductAvailable())throw new Exception();
           Delivery del = new Delivery();
           del.setProduct(product);
           product.setStockQuantity(product.getStockQuantity()-1);
           del.setUser(user);
           deliveryRepo.save(del);
           return new DeliveryResponse(product.getId(),user.getUid());
       }catch (Exception e){
           throw new  RuntimeException(e);
       }

    }

}
