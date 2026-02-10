package com.pm.billing_service.grpc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class BillingGRPCService extends BillingServiceGrpc.BillingServiceImplBase{
    private static final Logger log = LoggerFactory.getLogger(BillingGRPCService.class);
    @Override
    public void createBillingAccount(BillingRequest billingRequest, StreamObserver<BillingResponse> responseObserver) {
        log.info("createBillingAccount request received {}", billingRequest.toString());
        BillingResponse response = BillingResponse.newBuilder().setAccountId("12345").setStatus("active").build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
    
}
