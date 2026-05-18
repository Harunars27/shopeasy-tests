package shopeasy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;

class PriceCalculatorSpecTest {

    private PriceCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new PriceCalculator();
    }

    /** Boundary: basePrice at lower bound (0.0) — result must always be 0.0 */
    @Test
    void zeroBasePriceAlwaysReturnsZero() {
        assertThat(calculator.calculate(0.0, 10.0, 18.0)).isEqualTo(0.0);
    }

    /** Boundary: discountRate at lower bound (0%) — no discount applied */
    @Test
    void zeroDiscountMeansNoReduction() {
        assertThat(calculator.calculate(100.0, 0.0, 18.0)).isEqualTo(118.0);
    }

    /** Boundary: discountRate at upper bound (100%) — full discount wipes price */
    @Test
    void fullDiscountReturnsZero() {
        assertThat(calculator.calculate(100.0, 100.0, 18.0)).isEqualTo(0.0);
    }

    /** Boundary: taxRate at lower bound (0%) — no tax applied */
    @Test
    void zeroTaxMeansNoAddition() {
        assertThat(calculator.calculate(100.0, 10.0, 0.0)).isEqualTo(90.0);
    }

    /** Boundary: taxRate at upper bound (100%) — tax equals the discounted price */
    @Test
    void fullTaxDoublesTheDiscountedPrice() {
        assertThat(calculator.calculate(100.0, 10.0, 100.0)).isEqualTo(180.0);
    }

    /** Partition: Typical valid values within the equivalence classes */
    @ParameterizedTest(name = "base={0}, disc={1}%, tax={2}% => {3}")
    @CsvSource({
            "100.0, 10.0, 18.0, 106.2",
            "50.0,  20.0,  8.0,  43.2",
            "200.0, 50.0, 10.0, 110.0"
    })
    void typicalValues(double base, double disc, double tax, double expected) {
        assertThat(calculator.calculate(base, disc, tax)).isCloseTo(expected, within(0.001));
    }

    /** Partition (Invalid): Negative base price must throw AssertionError (due to Task 3 contracts) */
    @Test
    void negativeBasePriceThrowsAssertionError() {
        assertThatThrownBy(() -> calculator.calculate(-10.0, 10.0, 18.0))
                .isInstanceOf(AssertionError.class);
    }

    /** Partition (Invalid): Negative discount rate must throw AssertionError */
    @Test
    void negativeDiscountThrowsAssertionError() {
        assertThatThrownBy(() -> calculator.calculate(100.0, -5.0, 18.0))
                .isInstanceOf(AssertionError.class);
    }

    /** Partition (Invalid): Discount rate > 100 must throw AssertionError */
    @Test
    void excessiveDiscountThrowsAssertionError() {
        assertThatThrownBy(() -> calculator.calculate(100.0, 105.0, 18.0))
                .isInstanceOf(AssertionError.class);
    }

    /** Partition (Invalid): Negative tax rate must throw AssertionError */
    @Test
    void negativeTaxThrowsAssertionError() {
        assertThatThrownBy(() -> calculator.calculate(100.0, 10.0, -1.0))
                .isInstanceOf(AssertionError.class);
    }

    /** Partition (Invalid): Tax rate > 100 must throw AssertionError */
    @Test
    void excessiveTaxThrowsAssertionError() {
        assertThatThrownBy(() -> calculator.calculate(100.0, 10.0, 105.0))
                .isInstanceOf(AssertionError.class);
    }
}