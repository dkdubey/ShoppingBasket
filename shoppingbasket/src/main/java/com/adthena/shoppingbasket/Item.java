package com.adthena.shoppingbasket;

import java.math.BigDecimal;

public enum Item {
    Soup("Soup", new BigDecimal("0.65")),
    Bread("Bread", new BigDecimal("0.80")),
    Milk("Milk", new BigDecimal("1.30")),
    Apples("Apples", new BigDecimal("1.00"));

    public final String name;
    public final BigDecimal price;

    Item(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    public static Item fromString(String input) {
        for (Item item : Item.values()) {
            if (item.name.equalsIgnoreCase(input)) {
                return item;
            }
        }
        throw new IllegalArgumentException("Unknown item: " + input);
    }
}