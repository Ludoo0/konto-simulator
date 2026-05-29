package models;

import java.util.ArrayList;

public class BankAccount {
    private String accountId;
    private String ownerName;
    private Double balance;
    private ArrayList<Transaction> transactionHistory = new ArrayList<Transaction>();

    public BankAccount (String accountId, String ownerName, Double startBalance) {
        this.accountId = accountId;
        this.ownerName = ownerName;
        this.balance = startBalance;
    }

    public void changeBalance (double changeAmount) {
        this.balance+=changeAmount;
    }

    public String getAccountId () {
        return this.accountId;
    }

    public String getOwnerName () {
        return this.ownerName;
    }

    public Double getBalance () {
        return this.balance;
    }

    public ArrayList<Transaction> getTransactionHistory () {
        return new ArrayList<Transaction>(this.transactionHistory);
    }

    public Transaction getLastTransaction () {
        return transactionHistory.getLast();
    }

    public void addTransaction (Transaction newTransaction) {
        this.transactionHistory.add(newTransaction);
    }
}
