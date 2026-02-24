package org.example.cafe;

public class MainCafe {
    public static void main(String[] args) {

        MenuItem obj1 = new Coffee("3 in 1", 10);
        MenuItem.PriceInfo price1 = obj1.new PriceInfo();

        obj1.serve();
        price1.showPrice();

        MenuItem obj2 = new Snack("Cookies", 5);
        MenuItem.PriceInfo price2 = obj2.new PriceInfo();

        obj2.serve();
        price2.showPrice();


        double total = obj1.getPrice() + obj2.getPrice();
        System.out.println("Total: " + total);
    }
}
