package com.rikkeipay.service;

import com.rikkeipay.dto.TransferRequest;
import com.rikkeipay.dto.TransferResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class CoreBankingService {

    private static final Logger log =
            LoggerFactory.getLogger(CoreBankingService.class);

    private BigDecimal balance =
            new BigDecimal("5000000");

    public TransferResponse transfer(TransferRequest request) {

        log.info(
                "[CoreBanking] Processing transfer: " +
                        "senderAccountId={}, receiverAccountNumber={}, " +
                        "bankCode={}, amount={}",
                request.senderAccountId(),
                request.receiverAccountNumber(),
                request.bankCode(),
                request.amount()
        );

        if (request.amount().compareTo(balance) > 0) {

            log.warn(
                    "[CoreBanking] Transfer failed: insufficient balance. " +
                            "available={}, requested={}",
                    balance,
                    request.amount()
            );

            return new TransferResponse(
                    null,
                    TransferResponse.Status.FAILED,
                    "Insufficient balance. Available balance: "
                            + balance + " VND"
            );
        }

        balance = balance.subtract(request.amount());

        String transactionId =
                "TXN-" + UUID.randomUUID();

        log.info(
                "[CoreBanking] Transfer successful. " +
                        "transactionId={}, amount={}, remainingBalance={}",
                transactionId,
                request.amount(),
                balance
        );

        return new TransferResponse(
                transactionId,
                TransferResponse.Status.SUCCESS,
                "Transfer completed successfully. Remaining balance: "
                        + balance + " VND"
        );
    }

    public BigDecimal getBalance() {
        return balance;
    }
}