package ad241.pinyazenko;

public class Item {
    String name;
    float price;

    public Item(String name, float price) {
        this.name = name;
        this.price = price;
        if (price < 0) this.price = 0f;
    }

    public void increasePriceByPercent(float percent){
        price = price * (1 + percent / 100f);
        if (price < 0) price = 0f;
    }

    public void decreasePriceByPercent(float percent){
        price = price * (1 - percent / 100f);
        if (price < 0) price = 0f;
    }
}
