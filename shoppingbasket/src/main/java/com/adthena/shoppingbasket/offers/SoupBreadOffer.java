package com.adthena.shoppingbasket.offers;

import com.adthena.shoppingbasket.Item;
import com.adthena.shoppingbasket.Offer;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class SoupBreadOffer implements Offer {

    @Override
    public BigDecimal apply(List<Item> items, StringBuilder offerDetails) {
        long soupCount = items.stream().filter(i -> i == Item.Soup).count();
        long breadCount = items.stream().filter(i -> i == Item.Bread).count();

        long eligibleDiscounts = Math.min(soupCount / 2, breadCount);
        if (eligibleDiscounts == 0) return BigDecimal.ZERO;

        BigDecimal halfBread = Item.Bread.price.divide(new BigDecimal("2"), RoundingMode.HALF_UP);
        BigDecimal totalDiscount = halfBread.multiply(BigDecimal.valueOf(eligibleDiscounts));

        offerDetails.append(String.format("Buy 2 soups get bread half price: £%.2f%n", totalDiscount));
        return totalDiscount;
    }
}