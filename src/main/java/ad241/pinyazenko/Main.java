package ad241.pinyazenko;


public class Main {
    public static void main(String[] args) {
        Item phone = new Item("iPhone15", 32400);
        Item laptop = new Item("MacBook Pro Air", 50570);
        Item headphones = new Item("airpods pro 3", 12350);
        Item tablet = new Item("iPad 12", 26430);
        Item bigHeadphones = new Item("airpods max", 15760);

        Cart basket = new Cart(10);
        basket.addItem(phone);
        basket.addItem(laptop);
        basket.addItem(headphones);
        basket.addItem(tablet);
        basket.addItem(bigHeadphones);

        basket.sumItem();

        basket.increaseAllByPercent(15);
        basket.sumItem();

        basket.decreaseAllByPercent(30);
        basket.sumItem();
    }
}