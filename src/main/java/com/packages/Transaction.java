package tsiupackages.bankmanagementsystem;

import javafx.beans.property.*;

public class Transaction {
    private final IntegerProperty transactionId;
    private final StringProperty fromAccount;
    private final StringProperty toAccount;
    private final StringProperty transactionType;
    private final DoubleProperty amount;
    private final StringProperty date;

    public Transaction(int transactionId, String fromAccount, String toAccount,
                       String transactionType, double amount, String date) {
        this.transactionId = new SimpleIntegerProperty(transactionId);
        this.fromAccount = new SimpleStringProperty(fromAccount);
        this.toAccount = new SimpleStringProperty(toAccount);
        this.transactionType = new SimpleStringProperty(transactionType);
        this.amount = new SimpleDoubleProperty(amount);
        this.date = new SimpleStringProperty(date);
    }

    // Properties for TableView binding
    public IntegerProperty transactionIdProperty() { return transactionId; }
    public StringProperty fromAccountProperty() { return fromAccount; }
    public StringProperty toAccountProperty() { return toAccount; }
    public StringProperty transactionTypeProperty() { return transactionType; }
    public DoubleProperty amountProperty() { return amount; }
    public StringProperty dateProperty() { return date; }

    // Getters
    public int getTransactionId() { return transactionId.get(); }
    public String getFromAccount() { return fromAccount.get(); }
    public String getToAccount() { return toAccount.get(); }
    public String getTransactionType() { return transactionType.get(); }
    public double getAmount() { return amount.get(); }
    public String getDate() { return date.get(); }

    // Setters
    public void setTransactionId(int id) { this.transactionId.set(id); }
    public void setFromAccount(String from) { this.fromAccount.set(from); }
    public void setToAccount(String to) { this.toAccount.set(to); }
    public void setTransactionType(String type) { this.transactionType.set(type); }
    public void setAmount(double amount) { this.amount.set(amount); }
    public void setDate(String date) { this.date.set(date); }
}