package com.pm.patientservice.grpc;

import billing.BillingResponse;


public interface BillingServiceGrpcClient {
    BillingResponse createBillingAccount(String patientId, String name, String email);
}
