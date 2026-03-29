package DesignPattern;

interface Paymentt {
    void pay(double amount);
}

class BasicPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount);
    }
}

class PaymentDecorator implements Payment{
    private Payment payment;
    public PaymentDecorator(Payment payment) {
        this.payment = payment;
    }
    @Override
    public void pay(double amount) {
        payment.pay(amount);
    }
}


class LoggingDecorator extends PaymentDecorator {

    public LoggingDecorator(Payment payment) {
        super(payment);
    }

    public void pay(double amount) {
        System.out.println("Logging: Payment started");
        super.pay(amount);
    }
}

class FraudCheckDecorator extends PaymentDecorator {

    public FraudCheckDecorator(Payment payment) {
        super(payment);
    }

    public void pay(double amount) {
        System.out.println("Fraud Check: Verified");
        super.pay(amount);
    }
}

class DiscountDecorator extends PaymentDecorator {

    public DiscountDecorator(Payment payment) {
        super(payment);
    }

    public void pay(double amount) {
        double discountedAmount = amount * 0.9; // 10% discount
        System.out.println("Discount Applied: New amount = $" + discountedAmount);
        super.pay(discountedAmount);
    }
}

class EncryptionDecorator extends PaymentDecorator {

    public EncryptionDecorator(Payment payment) {
        super(payment);
    }

    public void pay(double amount) {
        System.out.println("Encrypting payment data...");
        super.pay(amount);
    }
}

public class DecoratorPattern {
    public static void main(String[] args) {

        Payment payment = new BasicPayment();

        // Add features dynamically
        payment = new LoggingDecorator(payment);
        payment = new FraudCheckDecorator(payment);
        payment = new DiscountDecorator(payment);
        payment = new EncryptionDecorator(payment);

        payment.pay(1000);
    }
}