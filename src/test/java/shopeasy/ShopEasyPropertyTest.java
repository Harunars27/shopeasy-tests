package shopeasy;

import net.jqwik.api.*;
import net.jqwik.api.constraints.*;

import static org.assertj.core.api.Assertions.*;

class ShopEasyPropertyTest {

    /**
     * Property: Identity - A 0% discount and 0% tax returns exactly the base price.
     * Bug class caught: Incorrect base price handling or mathematical calculation errors
     * when no adjustments are expected.
     */
    @Property
    void identityProperty(@ForAll @DoubleRange(min = 0, max = 10_000) double base) {
        PriceCalculator calc = new PriceCalculator();
        double result = calc.calculate(base, 0.0, 0.0);
        assertThat(result).isCloseTo(base, within(0.001));
    }

    /**
     * Property: Monotonicity - For a fixed base and tax, increasing the discount
     * rate never increases the final price.
     * Bug class caught: Logic errors where discounts accidentally add to the price
     * (e.g., wrong sign in the formula).
     */
    @Property
    void monotonicityProperty(
            @ForAll @DoubleRange(min = 0, max = 10_000) double base,
            @ForAll @DoubleRange(min = 0, max = 50) double lowDiscount,
            @ForAll @DoubleRange(min = 51, max = 100) double highDiscount,
            @ForAll @DoubleRange(min = 0, max = 100) double tax) {

        PriceCalculator calc = new PriceCalculator();
        double priceWithLowDiscount = calc.calculate(base, lowDiscount, tax);
        double priceWithHighDiscount = calc.calculate(base, highDiscount, tax);

        assertThat(priceWithHighDiscount).isLessThanOrEqualTo(priceWithLowDiscount);
    }

    /**
     * Property: Boundedness - The final price is always non-negative.
     * Bug class caught: Edge cases where calculations push the price below zero
     * (e.g., discount > 100).
     */
    @Property
    void finalPriceIsNeverNegative(
            @ForAll @DoubleRange(min = 0, max = 10_000) double base,
            @ForAll @DoubleRange(min = 0, max = 100) double discount,
            @ForAll @DoubleRange(min = 0, max = 100) double tax) {

        PriceCalculator calc = new PriceCalculator();
        double result = calc.calculate(base, discount, tax);
        assertThat(result).isGreaterThanOrEqualTo(0.0);
    }

    @Provide
    Arbitrary<Product> validProducts() {
        return Combinators.combine(
                Arbitraries.strings().alpha().ofMinLength(1).ofMaxLength(5),
                Arbitraries.doubles().between(0.01, 500.0)
        ).as((name, price) -> new Product("P-" + name, name, price, 100));
    }
}