package latihan5_dip.bad;

// MASALAH: High-level module directly depend on concrete classes
public class PaymentService {

    private CardValidator cardValidator;
    private FraudDetector fraudDetector;
    private PaymentGateway paymentGateway;
    private TransactionLogger transactionLogger;
    private NotificationSender notificationSender;

    public PaymentService() {
        // Create dependencies inside -> tight coupling
        this.cardValidator = new CardValidator();
        this.fraudDetector = new FraudDetector();
        this.paymentGateway = new PaymentGateway();
        this.transactionLogger = new TransactionLogger();
        this.notificationSender = new NotificationSender();
    }

    public void processPayment(String cardNumber, double amount, String customerEmail) {
        if (!cardValidator.validate(cardNumber)) {
            System.out.println("Payment failed: Invalid card");
            return;
        }

        if (fraudDetector.checkFraud(cardNumber, amount)) {
            System.out.println("Payment failed: Fraud detected");
            return;
        }

        String transactionId = paymentGateway.charge(cardNumber, amount);

        transactionLogger.log(transactionId, amount, "SUCCESS");

        notificationSender.sendNotification(customerEmail, "Payment Successful");
    }
}
