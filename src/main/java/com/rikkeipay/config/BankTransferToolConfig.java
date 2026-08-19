package com.rikkeipay.config;

import com.rikkeipay.dto.TransferRequest;
import com.rikkeipay.service.CoreBankingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.function.FunctionToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BankTransferToolConfig {

    private static final Logger log =
            LoggerFactory.getLogger(BankTransferToolConfig.class);

    private final CoreBankingService coreBankingService;

    public BankTransferToolConfig(
            CoreBankingService coreBankingService
    ) {
        this.coreBankingService = coreBankingService;
    }

    @Bean
    public ToolCallback bankTransferTool() {

        log.info(
                "[SpringAI-Tool] Registering Tool: bankTransferTool"
        );

        return FunctionToolCallback
                .builder(
                        "bankTransferTool",
                        coreBankingService::transfer
                )
                .description(
                        """
                        Execute a bank transfer from the user's source account
                        to a recipient bank account.

                        The tool checks the available balance before processing
                        the transfer. If the balance is sufficient, the amount
                        is deducted and a unique transaction ID is generated.
                        If the balance is insufficient, the transfer is rejected.
                        """
                )
                .inputType(TransferRequest.class)
                .build();
    }
}