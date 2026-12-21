
package application.storelib;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CartTest {

    private Product createProduct() {
        return new Product("Test Shirt", "P001",
                Category.CLOTHE, 5, 100.0) {
            @Override
            public void putOnSale(Object criterion, int percentage) {
            }
        };
    }

    @Test
    void testAddProduct() {
        Cart cart = new Cart();
        Product product = createProduct();

        cart.addProduct(product);

        assertEquals(1, cart.getItems().size());
        assertEquals("P001", cart.getItems().get(0).getId());
    }

    @Test
    void testFindProduct() {
        Cart cart = new Cart();
        cart.addProduct(createProduct());

        assertEquals(0, cart.findProduct("P001"));
        assertEquals(-1, cart.findProduct("P999"));
    }

    @Test
    void testUpdateProductQuantity() {
        Cart cart = new Cart();
        cart.addProduct(createProduct());

        cart.updateProduct("P001", 3);

        assertEquals(3, cart.getItems().get(0).getQuantity());
    }

    @Test
    void testRemoveAndClearCart() {
        Cart cart = new Cart();
        cart.addProduct(createProduct());

        cart.removeProduct("P001");
        assertTrue(cart.getItems().isEmpty());

        cart.addProduct(createProduct());
        cart.clearCart();

        assertTrue(cart.getItems().isEmpty());
    }
}
