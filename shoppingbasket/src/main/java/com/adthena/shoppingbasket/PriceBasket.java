package com.adthena.shoppingbasket;

public class PriceBasket {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: PriceBasket item1 item2 ...");
            return;
        }

        Basket basket = new Basket();
        for (String item : args) {
            basket.addItem(item);
        }

        basket.printReceipt();
    }
}
