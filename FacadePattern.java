package DesignPattern;

class PaymentValidator {
    void validate(String paymentType) {
        System.out.println(paymentType + " validated");
    }
}

class PaymentProcessor {
    void process(double amount) {
        System.out.println("Processed payment of $" + amount);
    }
}

class ReceiptGenerator {
    void generateReceipt(double amount) {
        System.out.println("Receipt generated for $" + amount);
    }
}

class NotificationService {
    void notifyUser(String user) {
        System.out.println("Notification sent to " + user);
    }
}

class PaymentFacade {
    private PaymentValidator validator;
    private PaymentProcessor processor;
    private ReceiptGenerator receipt;
    private NotificationService notifier;

    PaymentFacade() {
        validator = new PaymentValidator();
        processor = new PaymentProcessor();
        receipt = new ReceiptGenerator();
        notifier = new NotificationService();
    }

    // Single method the client calls
    void processPayment(String paymentType, double amount, String user) {
        validator.validate(paymentType);
        processor.process(amount);
        receipt.generateReceipt(amount);
        notifier.notifyUser(user);
    }
}

public class FacadePattern {
    public static void main(String[] args) {
        PaymentFacade payment = new PaymentFacade();
        payment.processPayment("JazzCash", 1500, "Hafeez Khan");
    }
}
