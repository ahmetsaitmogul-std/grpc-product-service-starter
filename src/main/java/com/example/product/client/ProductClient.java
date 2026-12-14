package com.example.product.client;

import com.example.product.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ManagedChannel.
        ManagedChannel channel= ManagedChannelBuilder
                .forAddress("localhost",9090)
                .usePlaintext().build();
        try {
            // TODO: Create generated blocking/asynchronous stub(s).
            ProductServiceGrpc.ProductServiceBlockingStub stub = ProductServiceGrpc.newBlockingStub(channel);
            ProductServiceGrpc.ProductServiceStub stub2 = ProductServiceGrpc.newStub(channel);
            // TODO: Test GetProduct and GetAvailableProducts.
            Product p1 = stub.getProduct(ProductRequest.newBuilder().setProductId(1).build());
            Product p2 = stub.getProduct(ProductRequest.newBuilder().setProductId(2).build());
            Product p3 = stub.getProduct(ProductRequest.newBuilder().setProductId(3).build());
            ProductListResponse products = stub.getAvailableProducts(ProductListRequest.newBuilder().build()).next();

            System.out.println("Available Products  : " + products.getProductsList());

            // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS).
            try {
                Product p8 = stub.withDeadlineAfter(2, TimeUnit.SECONDS).getProduct(ProductRequest.newBuilder().setProductId(8).build());
            } catch (StatusRuntimeException e) {
                //AI Supported Code Block for Catch.
                if (e.getStatus().getCode() == Status.Code.NOT_FOUND) {
                    System.out.println("Product not found: " + e.getStatus().getDescription());
                } else {
                    System.out.println("RPC failed: " + e.getStatus());
                }
            }
            // TODO: Consume StreamProducts and display products as they arrive.
            Iterator<Product> productStream = stub.streamProducts(ProductListRequest.newBuilder().build());
            while (productStream.hasNext()) {
                Product streamedProduct = productStream.next();
                System.out.println("Streamed product: " + streamedProduct.getName() + " - $" + streamedProduct.getPrice());
            }

            // TODO: Shut down the channel in a finally block.
        }finally {
            // 4. Shut down the channel in a finally block
            channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
        }





        //throw new UnsupportedOperationException("TODO: implement ProductClient");
    }
}
