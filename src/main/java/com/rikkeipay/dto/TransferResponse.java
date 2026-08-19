package com.rikkeipay.dto;

public record TransferResponse(
        String transactionId,
        Status status,
        String message
) {

    public enum Status {
        SUCCESS,
        FAILED
    }
}