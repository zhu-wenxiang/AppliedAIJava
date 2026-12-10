package org.acme.langchain4java.langchain4japis;


import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.output.structured.Description;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.UserMessage;

import java.time.LocalDate;

public class ExtractTransactionInfo {

    public record TransactionInfo
            (
                    @Description("full name") String name,
                    @Description("IBAN value") String iban,
                    @Description("Date of the transaction") LocalDate transactionDate,
                    @Description("Amount in dollars of the transaction")  double amount
            ) { }

    public interface Transaction {
        @UserMessage("Extract information about a transaction from {{it}}")
        TransactionInfo extract(String message);
    }

    public static void main(String[] args) {

        ChatModel model = OpenAiChatModel.builder()
                .baseUrl( "http://127.0.0.1:11434/v1")
                .apiKey("ollama")
                .modelName("hermes3:3b")
                .build();

        Transaction tx = AiServices.builder(Transaction.class)
                .chatModel(model)
                .build();

        TransactionInfo transactionInfo =
                tx.extract("My name is Alex; "
                        + "I did a transaction on July 4th, 2023 from my account "
                        + "with IBAN 123456789 of $25.5");

        System.out.println(transactionInfo);
    }
}
