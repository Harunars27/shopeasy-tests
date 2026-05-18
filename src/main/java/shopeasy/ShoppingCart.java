package shopeasy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShoppingCart {

    private final List<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        // Görev 3: assert pre-condition ekleniyor
        assert product != null && quantity > 0 : "Product must not be null and quantity must be > 0";

        int initialSize = itemCount();

        for (CartItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                // Görev 3: assert post-condition ekleniyor
                assert itemCount() >= initialSize : "Post-condition failed: item count decreased";
                return;
            }
        }
        items.add(new CartItem(product, quantity));
        // Görev 3: assert post-condition ekleniyor
        assert itemCount() >= initialSize : "Post-condition failed: item count decreased";
    }

    public void removeItem(String productId) {
        items.removeIf(item -> item.getProduct().getId().equals(productId));
    }

    public void updateQuantity(String productId, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(productId)) {
                item.setQuantity(quantity);
                return;
            }
        }
        throw new IllegalArgumentException("Product not found in cart: " + productId);
    }

    public double applyDiscount(double discountRate) {
        // Görev 3: assert pre-condition ekleniyor
        assert discountRate >= 0 && discountRate <= 100 : "Discount rate must be between 0 and 100";

        double rawTotal = total();
        double discounted = rawTotal - (rawTotal * discountRate / 100);

        // Görev 3: assert post-condition ekleniyor
        assert discountRate <= 0 || discounted <= rawTotal : "Post-condition failed: discount increased total";
        return discounted;
    }

    public double total() {
        double sum = 0;
        for (CartItem item : items) {
            sum += item.subtotal();
        }
        return sum;
    }

    public int itemCount() {
        return items.size();
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void clear() {
        items.clear();
    }

    @Override
    public String toString() {
        return String.format("ShoppingCart{items=%d, total=%.2f}", items.size(), total());
    }
}