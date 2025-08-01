package com.adthena.shoppingbasket.offers;

import com.adthena.shoppingbasket.Item;
import com.adthena.shoppingbasket.Offer;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class AppleDiscount implements Offer {
    @Override
    public BigDecimal apply(List<Item> items, StringBuilder offerDetails) {
        long count = items.stream().filter(i -> i == Item.Apples).count();
        if (count == 0) return BigDecimal.ZERO;

        BigDecimal discountPerApple = Item.Apples.price.multiply(new BigDecimal("0.10")).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalDiscount = discountPerApple.multiply(BigDecimal.valueOf(count));

        offerDetails.append(String.format("Apples 10%% off: £%.2f%n", totalDiscount));
        return totalDiscount;
    }
}
