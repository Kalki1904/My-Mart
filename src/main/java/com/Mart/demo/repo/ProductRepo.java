package com.Mart.demo.repo;

import com.Mart.demo.model.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("Select p from Product p where p.id =:id")
    Product findIdlock(@PathVariable int id);

}
