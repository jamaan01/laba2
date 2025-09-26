package ad241.pinyazenko;

public class Cart {
    Item[] arr;
    int size = 0;

    public Cart(int size){
        if (size <= 0) System.out.println("Invalid Size");
        this.arr = new Item[size];
    }

    public void addItem(Item product){
        if (size == arr.length){
            System.out.println("Корзина забита");
        }else{
            for(int i = 0; i < arr.length; i++){
                if (arr[i] == null){
                    arr[i] = product;
                    size++;
                    break;
                }
            }
        }
    }

    public void deleteItem() {
        if (size == 0) {
            System.out.println("Пустая корзина");
        } else {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != null) {
                    arr[i] = null;
                    size--;
                    break;
                }
            }
        }
    }

    public void sumItem(){
        float sum = 0;
        for(int i = 0; i < size; i++){
            sum += arr[i].price;
        }
        System.out.println(sum);
    }

    public void increaseAllByPercent(float percent){
        for(int i = 0; i < arr.length; i++){
            arr[i].increasePriceByPercent(percent);
        }
    }

    public void decreaseAllByPercent(float percent){
        for(int i = 0; i < arr.length; i++){
            arr[i].decreasePriceByPercent(percent);
        }
    }

}
