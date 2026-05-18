package shopeasy;

public class PriceCalculator {

    public double calculate(double basePrice, double discountRate, double taxRate) {
        // Görev 3: Pre-conditions (Ön koşullar)
        assert basePrice >= 0 : "Base price must be >= 0";
        assert discountRate >= 0 && discountRate <= 100 : "Discount rate must be between 0 and 100";
        assert taxRate >= 0 && taxRate <= 100 : "Tax rate must be between 0 and 100";

        double discounted = basePrice * (1.0 - discountRate / 100.0);
        double withTax    = discounted + (discounted * taxRate / 100.0);

        // Görev 3: Post-condition (Son koşul)
        assert withTax >= 0 : "Result must be >= 0";

        return withTax;
    }

    public double applyDiscountOnly(double basePrice, double discountRate) {
        return calculate(basePrice, discountRate, 0);
    }

    public double applyTaxOnly(double basePrice, double taxRate) {
        return calculate(basePrice, 0, taxRate);
    }
}