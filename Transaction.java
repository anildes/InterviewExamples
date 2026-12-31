package amrithatest;

import java.util.Date;

class Transaction {
    public static final String GROCERY = "grocery";
    private Integer id;
    private double amount;  // Changed amount to double
    private Date date;
    private String transactionType;

    public Transaction(Integer id, double amount, Date date, String transactionType) {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.transactionType = transactionType;
    }

    public String getTransactionType() {
        return transactionType;
    }
    
    public Integer getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "Transaction{id='" + id + "', amount=" + amount + ", type='" + transactionType + "'}";
    }
} 