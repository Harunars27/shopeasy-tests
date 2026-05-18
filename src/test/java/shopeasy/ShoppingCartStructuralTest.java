package shopeasy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ShoppingCartStructuralTest {

    private ShoppingCart cart;
    private Product apple;
    private Product banana;

    @BeforeEach
    void setUp() {
        cart   = new ShoppingCart();
        apple  = new Product("P001", "Apple",  1.50, 100);
        banana = new Product("P002", "Banana", 0.80, 50);
    }

    @Test
    void addItem_newProduct_addsToCart() {
        // We are adding an item that has not been added before. (Present Perfect Continuous vs Simple Past context)
        cart.addItem(apple, 2);
        assertThat(cart.itemCount()).isEqualTo(1);
        assertThat(cart.total()).isEqualTo(3.0);
    }

    @Test
    void addItem_existingProduct_increasesQuantity() {
        // We are increasing the quantity of an item that was added previously.
        cart.addItem(apple, 2);
        cart.addItem(apple, 3);
        assertThat(cart.itemCount()).isEqualTo(1);
        assertThat(cart.total()).isEqualTo(7.50);
    }

    @Test
    void removeItem_existingProduct_removesFromCart() {
        cart.addItem(apple, 2);
        cart.removeItem("P001");
        assertThat(cart.itemCount()).isZero();
    }

    @Test
    void removeItem_nonExistingProduct_doesNothing() {
        cart.addItem(apple, 2);
        cart.removeItem("P002"); // P002 is not in the cart
        assertThat(cart.itemCount()).isEqualTo(1);
    }

    @Test
    void updateQuantity_existingProduct_updatesCorrectly() {
        cart.addItem(apple, 2);
        cart.updateQuantity("P001", 5);
        assertThat(cart.total()).isEqualTo(7.50); // 5 * 1.50
    }

    @Test
    void updateQuantity_invalidQuantity_throwsException() {
        cart.addItem(apple, 2);
        assertThatThrownBy(() -> cart.updateQuantity("P001", 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Quantity must be > 0");
    }

    @Test
    void updateQuantity_nonExistingProduct_throwsException() {
        cart.addItem(apple, 2);
        assertThatThrownBy(() -> cart.updateQuantity("P002", 5))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void applyDiscount_validRate_appliesDiscount() {
        cart.addItem(apple, 2); // total is 3.0
        double discounted = cart.applyDiscount(10.0); // 10% discount
        assertThat(discounted).isEqualTo(2.70);
    }

    @Test
    void getItems_returnsUnmodifiableList() {
        cart.addItem(apple, 1);
        assertThatThrownBy(() -> cart.getItems().clear())
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void clear_removesAllItems() {
        cart.addItem(apple, 1);
        cart.addItem(banana, 1);
        cart.clear();
        assertThat(cart.itemCount()).isZero();
    }
}