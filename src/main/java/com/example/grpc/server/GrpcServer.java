package com.example.grpc.server;

import io.grpc.Server;
import io.grpc.ServerBuilder;

public class GrpcServer {
    public static void main(String[] args) throws Exception {

        Server server = ServerBuilder.forPort(9090)
                .addService(new StudentServiceImpl()).build();

        server.start();
        System.out.println(" gRPC Server started on port 9090");

        server.awaitTermination();
    }

}
