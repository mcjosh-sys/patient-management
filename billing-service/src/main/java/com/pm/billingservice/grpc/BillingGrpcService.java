package com.pm.billingservice.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc.BillingServiceImplBase;
import io.grpc.stub.StreamObserver;
import lombok.extern.java.Log;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
@Log
public class BillingGrpcService extends BillingServiceImplBase {

    @Override
    public void createBillingAccount(BillingRequest billingRequest,
            StreamObserver<BillingResponse> billingResponseObserver) {
        log.info("createBillingAccount request received: " + billingRequest.toString());

        // Business logic to create a billing account

        BillingResponse response = BillingResponse.newBuilder()
                .setAccountId("12345")
                .setStatus("ACTIVE")
                .build();
        billingResponseObserver.onNext(response);
        billingResponseObserver.onCompleted();
    }

}
