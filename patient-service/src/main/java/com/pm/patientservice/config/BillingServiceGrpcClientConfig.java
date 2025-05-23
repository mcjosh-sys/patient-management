package com.pm.patientservice.config;

import billing.BillingServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import lombok.extern.java.Log;

@Configuration
@Log
public class BillingServiceGrpcClientConfig {
    @Bean
    public ManagedChannel channel(@Value("${billing.service.address:localhost}") String serverAddress,
                                  @Value("${billing.service.grpc.port:9001}") int serverPort){
        log.info("Connecting to Billing Service GRPC service at %s:%s".formatted(serverAddress, serverPort));
        ManagedChannel channel = ManagedChannelBuilder.forAddress(serverAddress,serverPort).usePlaintext().build();
        // log.info("Connected to Billing Service GRPC service at {}:{}",serverAddress, serverPort);
        log.info(channel.toString());
        return channel;
    }

    @Bean
    public BillingServiceGrpc.BillingServiceBlockingStub blockingStub(ManagedChannel channel){
        return BillingServiceGrpc.newBlockingStub(channel);
    }
}
