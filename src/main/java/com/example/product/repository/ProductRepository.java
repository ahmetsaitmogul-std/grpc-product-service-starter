package com.example.product.repository;

import com.example.product.Product;
import com.example.product.client.ProductClient;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    // TODO: Store products in an appropriate collection.
    AtomicInteger index = new AtomicInteger(1);
    Map<Integer, Product> products = new HashMap<>();

    public ProductRepository(){
        Random random=new Random();

        for(int i=0;i<7;i++){
            int productId=index.getAndIncrement();
            Product p = Product.newBuilder()
                    .setProductId(productId)
                    .setName("TestName_" + i)
                    .setDescription("TestDescription_" + i)
                    .setPrice(random.nextDouble(1, 100))
                    .setAvailable(true)
                    .setCategory(" ")
                    .build();
            products.put(productId,p);
        }
    }
    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        Product result=products.get(productId);
        if(result==null)
            return Optional.empty();
        return Optional.of(result);
    }

    public List<com.example.product.Product> findAll() {
        return products.values().stream().toList();
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        List<Product> productList=findAll();
        return productList.stream().filter(it->(it.getAvailable()==true)).toList();
    }
}
