package tsiupackages.bankmanagementsystem;

import javafx.beans.property.*;

public class Account {
    private final StringProperty account_id;
    private final StringProperty accountOwner;
    private final DoubleProperty balance;

    // Constructor
    public Account(String account_id, String accountOwner, double balance) {
        this.account_id = new SimpleStringProperty(account_id);
        this.accountOwner = new SimpleStringProperty(accountOwner);
        this.balance = new SimpleDoubleProperty(balance);
    }

    // Properties for TableView binding
    public StringProperty account_idProperty() {
        return account_id;
    }

    public StringProperty accountOwnerProperty() {
        return accountOwner;
    }

    public DoubleProperty balanceProperty() {
        return balance;
    }

    // Getters
    public String getAccount_id() {
        return account_id.get();
    }

    public String getAccountOwner() {
        return accountOwner.get();
    }

    public double getBalance() {
        return balance.get();
    }

    // Setters
    public void setAccount_id(String id) {
        this.account_id.set(id);
    }

    public void setAccountOwner(String owner) {
        this.accountOwner.set(owner);
    }

    public void setBalance(double balance) {
        this.balance.set(balance);
    }
}
