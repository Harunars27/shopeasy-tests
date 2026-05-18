package shopeasy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ContractTest {

    private ShoppingCart cart;
    private PriceCalculator calculator;
    private Product product;

    @BeforeEach
    void setUp() {
        cart       = new ShoppingCart();
        calculator = new PriceCalculator();
        product    = new Product("P001", "Widget", 10.0, 50);
    }

    // --- ShoppingCart Contracts ---

    @Test
    void addItem_nullProduct_shouldViolatePreCondition() {
        assertThatThrownBy(() -> cart.addItem(null, 1))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void addItem_zeroQuantity_shouldViolatePreCondition() {
        assertThatThrownBy(() -> cart.addItem(product, 0))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void addItem_validInput_shouldNotThrow() {
        assertThatCode(() -> cart.addItem(product, 3)).doesNotThrowAnyException();
        // The item has been added. (Present Perfect)
        assertThat(cart.itemCount()).isGreaterThan(0);
    }

    @Test
    void applyDiscount_negativeRate_shouldViolatePreCondition() {
        cart.addItem(product, 1);
        assertThatThrownBy(() -> cart.applyDiscount(-10.0))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void applyDiscount_excessiveRate_shouldViolatePreCondition() {
        cart.addItem(product, 1);
        assertThatThrownBy(() -> cart.applyDiscount(110.0))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void applyDiscount_validRate_shouldSatisfyPostCondition() {
        cart.addItem(product, 1);
        assertThatCode(() -> {
            double discounted = cart.applyDiscount(10.0);
            assertThat(discounted).isLessThan(cart.total());
        }).doesNotThrowAnyException();
    }

    // --- PriceCalculator Contracts ---

    @Test
    void calculate_validInput_shouldNotThrow() {
        assertThatCode(() -> calculator.calculate(100.0, 10.0, 18.0)).doesNotThrowAnyException();
    }

    @Test
    void calculate_negativeBasePrice_shouldViolatePreCondition() {
        assertThatThrownBy(() -> calculator.calculate(-10.0, 10.0, 18.0))
                .isInstanceOf(AssertionError.class);
    }
}