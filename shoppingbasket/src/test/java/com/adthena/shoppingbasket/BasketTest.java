package com.adthena.shoppingbasket;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class BasketTest {
    private String runBasket(String... items) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        Basket basket = new Basket();
        for (String item : items) {
            basket.addItem(item);
        }
        basket.printReceipt();
        return out.toString();
    }

    @Test
    void testNoOffers() {
        String output = runBasket("Milk");
        assertTrue(output.contains("Subtotal: £1.30"));
        assertTrue(output.contains("(No offers available)"));
        assertTrue(output.contains("Total price: £1.30"));
    }

    @Test
    void testAppleDiscount() {
        String output = runBasket("Apples");
        assertTrue(output.contains("Subtotal: £1.00"));
        assertTrue(output.contains("Apples 10% off: £0.10"));
        assertTrue(output.contains("Total price: £0.90"));
    }

    @Test
    void testSoupBreadOffer() {
        String output = runBasket("Soup", "Soup", "Bread");
        assertTrue(output.contains("Subtotal: £2.10"));
        assertTrue(output.contains("Buy 2 soups get bread half price: £0.40"));
        assertTrue(output.contains("Total price: £1.70"));
    }

    @Test
    void testAllOffers() {
        String output = runBasket("Soup", "Soup", "Bread", "Apples");
        assertTrue(output.contains("Subtotal: £3.10"));
        assertTrue(output.contains("Apples 10% off: £0.10"));
        assertTrue(output.contains("Buy 2 soups get bread half price: £0.40"));
        assertTrue(output.contains("Total price: £2.60"));
    }
}