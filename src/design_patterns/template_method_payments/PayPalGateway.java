package design_patterns.template_method_payments;

public class PayPalGateway extends AbstractPaymentGateway {

    private static final String PROVIDER_LABEL = "PAYPAL";

    @Override
    protected void doCharge(String payerId, double amount) {
        System.out.printf("[%s] Invoiced %.2f to account %s%n", PROVIDER_LABEL, amount, payerId);
    }
}