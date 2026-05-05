package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import pages.*;

import static org.junit.jupiter.api.Assertions.*;

public class CartTest extends BaseTest {

    @Test
    void addAndRemoveProductTest() {

        HomePage home = new HomePage(page);
        ProductPage product = new ProductPage(page);
        CartPage cart = new CartPage(page);

        home.open();

        assertEquals("STORE", page.title());

        home.selectProduct("Samsung galaxy s6");

        product.addToCart();

        page.waitForTimeout(3000);

        cart.openCart();

        page.waitForTimeout(3000);

        assertTrue(cart.isProductVisible("Samsung galaxy s6"));

        cart.deleteProduct();

        page.waitForTimeout(2000);

        assertFalse(cart.isProductVisible("Samsung galaxy s6"));
    }
}