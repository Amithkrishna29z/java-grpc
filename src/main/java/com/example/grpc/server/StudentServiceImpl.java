package com.example.grpc.server;

import com.example.grpc.StudentServiceGrpc;
import com.example.grpc.StudentRequest;
import com.example.grpc.StudentResponse;

import io.grpc.stub.StreamObserver;

public class StudentServiceImpl extends StudentServiceGrpc.StudentServiceImplBase {

    @Override
    public void getStudent(StudentRequest request, StreamObserver<StudentResponse> responObserver) {
        int id = request.getId();

        // dummy response
        StudentResponse response = StudentResponse.newBuilder().setId(id).setName("Amith").setEmail("amith@gmail.com")
                .build();

        responObserver.onNext(response);
        responObserver.onCompleted();
    }

    @Override
    public void getAllStudents(StudentRequest request, StreamObserver<StudentResponse> responObserver) {

        for(int i=1; i<=3;i++) {
            StudentResponse response = StudentResponse.newBuilder().setId(i).setName("Student "+i).setEmail("Student "+i+"@gmail.com").build();
            responObserver.onNext(response);
        }
        responObserver.onCompleted();
    }

}
