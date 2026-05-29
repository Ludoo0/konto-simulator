import models.BankAccount;
import models.Transaction;
import services.TransactionSystem;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        boolean repeat = true;
        ArrayList<BankAccount> accounts = new ArrayList<BankAccount>();
        BankAccount currentAccount = null;
        Scanner scanner = new Scanner(System.in);

        TransactionSystem ts = new TransactionSystem(accounts);

        while(repeat) {
            if (currentAccount == null) {
                System.out.printf("1 - Sign in to Account %n2 - Create new Account %n0 - Beenden%n");
                String selection = scanner.nextLine();
                switch (selection){
                    case "1":
                        System.out.println("Please provice your Account Id");
                        String id = scanner.nextLine();
                        currentAccount = accounts.stream().filter(x -> x.getAccountId().equals(id)).findFirst().orElse(null);
                        break;
                    case "2":
                        System.out.println("Please provide your Name");
                        String name = scanner.nextLine();
                        System.out.printf("Hello %s, with what balance would you like to start with?%n", name);
                        String balanceAsString = scanner.nextLine();
                        double balance = 0.0;
                        try {
                            balance = Double.parseDouble(balanceAsString);
                        } catch (RuntimeException e) {
                            IO.println("Please provide a valid number");
                            break;
                        }
                        if (balance < 0) {
                            IO.println("Start balance can't be smaller than zero!");
                            break;
                        }
                        UUID accountIdAsUUID = UUID.randomUUID();
                        String accountId = accountIdAsUUID.toString();
                        BankAccount account = new BankAccount(accountId, name, balance);
                        accounts.add(account);
                        System.out.printf("Account created successfully! The ID of your Account is %s.%n", accountId);
                        break;
                    case "0":
                        repeat = false;
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Please provide a correct selection!");

                }
                System.out.println();
            } else {
                System.out.print("""
                        1 - Konto anzeigen
                        2 - Geld einzahlen
                        3 - Geld auszahlen
                        4 - Überweisen
                        5 - Transaktionen anzeigen
                        6 - Account ausloggen
                        0 - Beenden
                        """);
                String selection = scanner.nextLine();
                switch ( selection ) {
                    case "1":
                        String name = currentAccount.getOwnerName();
                        String id = currentAccount.getAccountId();
                        Double balance = currentAccount.getBalance();
                        String lastTransactionString;
                        try {
                            Transaction lastTransaction = currentAccount.getLastTransaction();

                            lastTransactionString = String.format("-----Last Transaction----- %nType: %s %nAmount: %.2f %nTimestamp: %s %nSender: %s %nRecipient: %s %n", lastTransaction.getType(), lastTransaction.getAmount(),lastTransaction.getTimestampAsString(), lastTransaction.getSender(), lastTransaction.getRecipient());
                        } catch (NoSuchElementException e) {
                            lastTransactionString = "";
                        }


                        System.out.printf("----- Account ----- %nName: %s %nAccount ID: %s %nBalance: %.2f %n %s%n", name, id, balance, lastTransactionString);
                        scanner.nextLine();
                        break;
                    case "2":
                        IO.println("Wie viel Geld willst du einzahlen?");
                        try {
                            String depositAmountAsString = scanner.nextLine();
                            Double depositAmount = Double.parseDouble(depositAmountAsString);
                            ts.deposit(currentAccount, depositAmount);
                            System.out.printf("Erfolgreich %.2f eingezahlt! %n%n", depositAmount);
                        } catch (RuntimeException e) {
                            IO.println("Please provide a valid number bigger than 0!");
                        }
                        break;
                    case "3":
                        IO.println("Wie viel Geld willst du auszahlen?");
                        try {
                            String withdrawAmountAsString = scanner.nextLine();
                            Double withdrawAmount = Double.parseDouble(withdrawAmountAsString);
                            ts.withdraw(currentAccount, withdrawAmount);
                            System.out.printf("Erfolgreich %.2f ausgezahlt! %n%n", withdrawAmount);
                        } catch (RuntimeException e) {
                            IO.println(e.getMessage());
                        }
                        break;
                    case "4":
                        IO.println("An welche Konto Id willst du überweisen?");
                        String recipientId = scanner.nextLine();
                        IO.println("Wie viel willst du überweisen?");
                        String amountAsString = scanner.nextLine();
                        try {
                            Double amount = Double.parseDouble(amountAsString);

                            ts.transfer(currentAccount.getAccountId(), recipientId, amount);
                        } catch (RuntimeException e) {
                            IO.println(e.getMessage());
                        }
                        break;
                    case "5":
                        ArrayList<Transaction> transactionHistory = currentAccount.getTransactionHistory();
                        List<Transaction> lastTransactions;
                        if (transactionHistory.size()>10) {
                            lastTransactions = transactionHistory.subList((transactionHistory.size()-10), transactionHistory.size());
                        } else {
                            lastTransactions = transactionHistory;
                        }
                        if (!lastTransactions.isEmpty()){
                            lastTransactions.forEach(x -> {
                                System.out.printf("-----Transaction----- %nType: %s %nAmount: %.2f %nTimestamp: %s %nSender: %s %nRecipient: %s %n", x.getType(), x.getAmount(), x.getTimestampAsString(), x.getSender(), x.getRecipient());
                            });
                        } else {
                            System.out.println("No Transaction done yet!");
                        }


                        break;
                    case "6":
                        currentAccount = null;
                        break;
                    case "0":
                        repeat = false;
                        System.exit(0);
                        break;
                }
                System.out.println();
            }

        }

    }
}
