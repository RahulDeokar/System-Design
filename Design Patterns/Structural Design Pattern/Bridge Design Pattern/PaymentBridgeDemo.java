// Implementation Interface - Different Payment Gateways
interface PaymentProcessor {
    void processPayment(double amount);
    boolean validateTransaction();
}

// Concrete Implementation 1 - Stripe
class StripePayment implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing $" + amount + " through Stripe API");
        System.out.println("Connecting to Stripe servers...");
    }
    
    @Override
    public boolean validateTransaction() {
        System.out.println("Stripe: Validating with 3D Secure");
        return true;
    }
}

// Concrete Implementation 2 - PayPal
class PayPalPayment implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing $" + amount + " through PayPal Gateway");
        System.out.println("Redirecting to PayPal...");
    }
    
    @Override
    public boolean validateTransaction() {
        System.out.println("PayPal: Checking account balance");
        return true;
    }
}

// Concrete Implementation 3 - Razorpay
class RazorpayPayment implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing ₹" + amount + " through Razorpay");
        System.out.println("UPI/Card processing initiated...");
    }
    
    @Override
    public boolean validateTransaction() {
        System.out.println("Razorpay: OTP verification");
        return true;
    }
}

// Abstraction - Payment Types
abstract class Payment {
    protected PaymentProcessor processor;
    
    public Payment(PaymentProcessor processor) {
        this.processor = processor;
    }
    
    abstract void makePayment(double amount);
}

// Refined Abstraction 1 - One-time Payment
class OneTimePayment extends Payment {
    public OneTimePayment(PaymentProcessor processor) {
        super(processor);
    }
    
    @Override
    void makePayment(double amount) {
        System.out.println("\n=== ONE-TIME PAYMENT ===");
        if (processor.validateTransaction()) {
            processor.processPayment(amount);
            System.out.println("Payment completed successfully!");
        }
    }
}

// Refined Abstraction 2 - Subscription Payment
class SubscriptionPayment extends Payment {
    private String frequency;
    
    public SubscriptionPayment(PaymentProcessor processor, String frequency) {
        super(processor);
        this.frequency = frequency;
    }
    
    @Override
    void makePayment(double amount) {
        System.out.println("\n=== SUBSCRIPTION PAYMENT (" + frequency + ") ===");
        if (processor.validateTransaction()) {
            processor.processPayment(amount);
            System.out.println("Subscription activated!");
            System.out.println("Auto-renewal: " + frequency);
        }
    }
}

// Refined Abstraction 3 - Refund Payment
class RefundPayment extends Payment {
    public RefundPayment(PaymentProcessor processor) {
        super(processor);
    }
    
    @Override
    void makePayment(double amount) {
        System.out.println("\n=== REFUND PROCESSING ===");
        processor.processPayment(amount);
        System.out.println("Refund initiated - will reflect in 5-7 days");
    }
}

// Main Demo
public class PaymentBridgeDemo {
    public static void main(String[] args) {
        // One-time payment with Stripe
        Payment payment1 = new OneTimePayment(new StripePayment());
        payment1.makePayment(99.99);
        
        // Subscription with PayPal
        Payment payment2 = new SubscriptionPayment(new PayPalPayment(), "Monthly");
        payment2.makePayment(29.99);
        
        // Refund with Razorpay
        Payment payment3 = new RefundPayment(new RazorpayPayment());
        payment3.makePayment(49.99);
        
        // One-time payment with Razorpay
        Payment payment4 = new OneTimePayment(new RazorpayPayment());
        payment4.makePayment(199.00);
    }
}