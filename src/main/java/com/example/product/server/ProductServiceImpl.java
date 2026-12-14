package com.example.product.server;

import com.example.product.*;
import com.example.product.ProductServiceGrpc.ProductServiceImplBase;
import com.example.product.repository.ProductRepository;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;

import java.util.List;
import java.util.Optional;

/**
 * TODO: After defining product.proto and generating sources, extend the
 * generated ProductServiceGrpc.ProductServiceImplBase class.
 *
 * Implement the three RPC methods required by the lab handout:
 * - GetProduct: unary response; use NOT_FOUND for an unknown ID.
 * - GetAvailableProducts: return one response containing available products.
 * - StreamProducts: send available products individually to the observer.
 */
public class ProductServiceImpl extends ProductServiceImplBase {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    // TODO: Extend the generated service base class and override RPC methods.

    @Override
    public void getProduct(ProductRequest request, StreamObserver<Product> responseObserver) {
        try{
        Optional<Product> candidate=repository.findById(request.getProductId());
        if(candidate.isPresent()) {
            responseObserver.onNext(candidate.get());
            responseObserver.onCompleted();
        }
        else {
            responseObserver.onError(
                    Status.NOT_FOUND
                            .withDescription("Product not found with ID: " + request.getProductId())
                            .asRuntimeException()
            );
        }
        }catch (Exception e){
            //This part is developed together with ai support.(Catch Blocks)
            responseObserver.onError(
                    Status.INTERNAL
                            .withDescription("Error retrieving product")
                            .withCause(e)
                            .asRuntimeException()
            );
        }
    }

    @Override
    public void getAvailableProducts(ProductListRequest request, StreamObserver<ProductListResponse> responseObserver) {
       try {
           List<Product> products = repository.findAvailable();
           ProductListResponse response = ProductListResponse.newBuilder().addAllProducts(products).build();
           responseObserver.onNext(response);
           responseObserver.onCompleted();
       }catch (Exception e){
           //This part is developed together with ai support,too.(Catch Blocks)
           responseObserver.onError(
                   Status.INTERNAL
                           .withDescription("Error retrieving available products")
                           .withCause(e)
                           .asRuntimeException()
           );
       }
    }

    @Override
    public void streamProducts(ProductListRequest request, StreamObserver<Product> responseObserver) {
        try {
            List<Product> products = repository.findAll();
            for (Product p : products) {
                responseObserver.onNext(p);
            }
            responseObserver.onCompleted();
        }catch (Exception e){
            //This part is developed together with ai support,too.(Catch Blocks)
            responseObserver.onError(
                    Status.INTERNAL
                            .withDescription("Error streaming available products")
                            .withCause(e)
                            .asRuntimeException()
            );
        }

    }
}
