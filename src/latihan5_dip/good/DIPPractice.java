package latihan5_dip.good;

public class DIPPractice {

    public static void main(String[] args) {

        CardValidator validator = new LuhnCardValidator();
        FraudDetector fraudChecker = new RuleBasedFraudDetector();
        PaymentGateway gateway = new StripePaymentGateway();
        TransactionLogger logger = new DatabaseTransactionLogger();
        NotificationSender notifier = new EmailNotificationSender();

        PaymentService service = new PaymentService(
                validator,
                fraudChecker,
                gateway,
                logger,
                notifier
        );

        service.processPayment("123456789012", 5000, "user@gmail.com");
    }
}
