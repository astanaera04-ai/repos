package design_patterns.template_method_payments;

public class OneTimePayment extends Payment {

    public OneTimePayment(PaymentGateway gateway) {
        super(gateway);
    }

    @Override
    protected double computeFinalAmount(double baseAmount) {
        return baseAmount;
    }
}