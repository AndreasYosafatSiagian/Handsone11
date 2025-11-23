package latihan5_dip.good;

public class PaymentService {

    private final CardValidator cardValidator;
    private final FraudDetector fraudDetector;
    private final PaymentGateway paymentGateway;
    private final TransactionLogger transactionLogger;
    private final NotificationSender notificationSender;

    public PaymentService(
            CardValidator cardValidator,
            FraudDetector fraudDetector,
            PaymentGateway paymentGateway,
            TransactionLogger transactionLogger,
            NotificationSender notificationSender) {

        this.cardValidator = cardValidator;
        this.fraudDetector = fraudDetector;
        this.paymentGateway = paymentGateway;
        this.transactionLogger = transactionLogger;
        this.notificationSender = notificationSender;
    }

    public void processPayment(String cardNumber, double amount, String email) {

        System.out.println("[PaymentService] Processing...");

        if (!cardValidator.validate(cardNumber)) {
            System.out.println("FAILED: Card invalid");
            return;
        }

        if (fraudDetector.checkFraud(cardNumber, amount)) {
            System.out.println("FAILED: Fraud detected");
            return;
        }

        String txn = paymentGateway.charge(cardNumber, amount);

        transactionLogger.log(txn, amount, "SUCCESS");
        notificationSender.sendNotification(email, "Payment successful");
    }
}
