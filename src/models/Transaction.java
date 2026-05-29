package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    public enum TransactionType {
        DEPOSIT,
        WITHDRAWAL,
        TRANSFER
    }

    private String type;
    private Double amount;
    private LocalDateTime timestamp;
    private String sender;
    private String recipient;

    public Transaction(String type, Double amount, String sender, String recipient) {
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.sender = sender;
        this.recipient = recipient;
    }

    public String getType () {
        return this.type;
    }

    public Double getAmount () {
        return this.amount;
    }

    public LocalDateTime getTimestamp () {
        return this.timestamp;
    }

    public String getTimestampAsString () {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return formatter.format(this.timestamp);
    }

    public String getSender () {
        return this.sender;
    }

    public String getRecipient () {
        return this.recipient;
    }
}
