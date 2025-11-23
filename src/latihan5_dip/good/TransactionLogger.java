package latihan5_dip.good;

// Abstraction
public interface TransactionLogger {
    void log(String transactionId, double amount, String status);
}
