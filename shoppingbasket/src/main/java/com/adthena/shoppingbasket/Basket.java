package com.adthena.shoppingbasket;

import com.adthena.shoppingbasket.offers.AppleDiscount;
import com.adthena.shoppingbasket.offers.SoupBreadOffer;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Basket {
    private final List<Item> items = new ArrayList<>();
    private final List<Offer> offers = List.of(
            new AppleDiscount(),
            new SoupBreadOffer()
    );

    public void addItem(String itemStr) {
        items.add(Item.fromString(itemStr));
    }

    public void printReceipt() {
        BigDecimal subtotal = items.stream()
                .map(i -> i.price)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.printf("Subtotal: £%.2f%n", subtotal);

        BigDecimal totalDiscount = BigDecimal.ZERO;
        StringBuilder offerDetails = new StringBuilder();

        for (Offer offer : offers) {
            totalDiscount = totalDiscount.add(offer.apply(items, offerDetails));
        }

        if (totalDiscount.compareTo(BigDecimal.ZERO) == 0) {
            System.out.println("(No offers available)");
        } else {
            System.out.print(offerDetails);
        }

        BigDecimal finalTotal = subtotal.subtract(totalDiscount).setScale(2, RoundingMode.HALF_UP);
        System.out.printf("Total price: £%.2f%n", finalTotal);
    }
}
