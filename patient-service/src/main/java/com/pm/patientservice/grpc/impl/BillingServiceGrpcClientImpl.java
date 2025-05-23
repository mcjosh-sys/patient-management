package com.pm.patientservice.grpc.impl;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import com.pm.patientservice.grpc.BillingServiceGrpcClient;
import lombok.extern.java.Log;
import org.springframework.stereotype.Service;

@Service
@Log
public class BillingServiceGrpcClientImpl implements BillingServiceGrpcClient {
    private final BillingServiceGrpc.BillingServiceBlockingStub blockingStub;

    public BillingServiceGrpcClientImpl(
            BillingServiceGrpc.BillingServiceBlockingStub blockingStub) {
        this.blockingStub = blockingStub;
    }

    @Override
    public BillingResponse createBillingAccount(String patientId, String name, String email){
        BillingRequest request = BillingRequest.newBuilder()
                .setPatientId(patientId)
                .setName(name)
                .setEmail(email)
                .build();
        return blockingStub.createBillingAccount(request);
    }
}
