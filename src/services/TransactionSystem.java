package services;

import exceptions.accountNotFoundException;
import exceptions.amountSmallerThanZeroException;
import exceptions.insufficientFundsException;
import models.BankAccount;
import models.Transaction;

import java.util.ArrayList;

public class TransactionSystem {
    private ArrayList<BankAccount> accounts;

    public TransactionSystem(ArrayList<BankAccount> accounts) {
        this.accounts = accounts;
    }

    public void transfer(String senderId, String recipientId, Double amount) {
        BankAccount sender = accounts.stream()
                .filter(x -> x.getAccountId().equals(senderId))
                .findFirst()
                .orElse(null);

        BankAccount recipient = accounts.stream()
                .filter(x -> x.getAccountId().equals(recipientId))
                .findFirst()
                .orElse(null);

        if (sender == null) {
            throw new accountNotFoundException("Sender");
        }
        if (recipient == null) {
            throw new accountNotFoundException("Recipient");
        }

        if (amount <= 0) {
            throw new amountSmallerThanZeroException(amount);
        }

        if (amount > sender.getBalance()) {
            throw new insufficientFundsException();
        }

        sender.changeBalance(-amount);
        recipient.changeBalance(amount);

        Transaction transferTransaction = new Transaction("Transfer", amount, senderId, recipientId);
        sender.addTransaction(transferTransaction);
        recipient.addTransaction(transferTransaction);
    }

    public void deposit (BankAccount account, Double amount) {
        if (amount<=0){
            throw new amountSmallerThanZeroException(amount);
        }
        account.changeBalance(amount);
        Transaction depositTransaction = new Transaction("Deposit", amount, null, account.getAccountId());
        account.addTransaction(depositTransaction);
    }
    public void withdraw (BankAccount account, Double amount) {
        if (amount<=0) {
            throw new amountSmallerThanZeroException(amount);
        }
        if (amount>account.getBalance()) {
            throw new insufficientFundsException();
        }
        account.changeBalance(-(amount));
        Transaction withdrawTransaction = new Transaction("Withdrawal", amount, account.getAccountId(), null);
        account.addTransaction(withdrawTransaction);
    }
}