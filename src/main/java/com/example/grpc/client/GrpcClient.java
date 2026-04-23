package com.example.grpc.client;

import java.util.Iterator;

import com.example.grpc.StudentRequest;
import com.example.grpc.StudentResponse;
import com.example.grpc.StudentServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class GrpcClient {

    public static void main(String[] args) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9090).usePlaintext().build();

        StudentServiceGrpc.StudentServiceBlockingStub stub = StudentServiceGrpc.newBlockingStub(channel);

        StudentRequest request = StudentRequest.newBuilder()
                .setId(1).build();

        StudentResponse response = stub.getStudent(request);

        System.out.println(" Student ID: " + response.getId());
        System.out.println(" Name: " + response.getName());
        System.out.println(" Email: " + response.getEmail());
        System.out.println(" =====================================================");

        Iterator<StudentResponse> responses = stub.getAllStudents(request);
        while (responses.hasNext()) {
            StudentResponse res = responses.next();
            System.out.println(res.getName());
        }

        channel.shutdown();
    }

}
