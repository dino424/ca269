/**
 * Class Item
 * Represents Food Items
 * has name, weight, price
 */
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
import java.util.LinkedHashMap;
import java.util.Map;

class Item {
    private final String name;
    private final double price;

    /**
     * Creates an Item
     * @param name of item
     * @param price of item
     */
    Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return this.name;
    }
    public double getPrice() {
        return this.price;
    }

    public String toString() {
        return this.name + " " + this.price;
    }
}

class Basket {
    private final Stack<Item> basket;

    Basket() {
        this.basket = new Stack<Item>();
    }

    public void addItem(Item item) {
        this.basket.push(item);

    }

    public Item removeItem() {
        if (!this.basket.isEmpty()){
            return this.basket.pop();
        } else{
            return null;
        }

    }

    public String toString() {
        return "basket:" + this.basket.toString();
    }
}
class Checkout {
    private final Queue<Item> checkout;

    Checkout(Basket basket) {
        this.checkout = new LinkedList<>();
        for (Item i = basket.removeItem(); i != null; i = basket.removeItem()){
            this.addItem(i);
        }
    }

    public void addItem(Item item) {
        this.checkout.add(item);
    }

    public Item removeItem() {
        if(!this.checkout.isEmpty()){
            return this.checkout.remove();
        }else{
            return null;
        }
    }

    public String toString() {
        return "checkout:" + this.checkout.toString();
    }
}

class Bill {
    private final Map<String,Integer> basket;
    private double price;

    Bill(Checkout checkout) {
        this.basket = new LinkedHashMap<>();
        price = 0;
        for (Item i = checkout.removeItem(); i != null; i = checkout.removeItem()){
            billItem(i);
        }

    }

    public void billItem(Item item) {
        if(basket.containsKey(item.getName())){
            basket.put(item.getName(), basket.get(item.getName()) + 1);
            this.price = this.price + item.getPrice();
        }else{
            basket.put(item.getName(), 1);
            this.price = this.price + item.getPrice();
        }
    }

    public double getTotal() {
        return this.price;
    }

    public String toString() {
        String output = "";
        for(String item: this.basket.keySet()) {
            output += item + " (" + this.basket.get(item) + "nos)\n";
        }
        return output + "total: " + this.price;
    }


}

class ShopInventory2 {
    public static void main(String[] args) {
    Basket basket = new Basket();
    loadBasket(basket);
    // System.out.println(basket); // for DEBUG
    Checkout checkout = new Checkout(basket);
    // System.out.println(checkout); // for DEBUG
    Bill bill = new Bill(checkout);
    System.out.println(bill);
}

static void loadBasket(Basket basket) {
    basket.addItem(new Item("Twinings Earl Grey Tea", 4.50));
    basket.addItem(new Item("Folans Orange Marmalade", 4.00));
    basket.addItem(new Item("Free-range Eggs", 3.35));
    basket.addItem(new Item("Brennan's Bread", 2.15));
    basket.addItem(new Item("Ferrero Rocher", 7.00));
    basket.addItem(new Item("Ferrero Rocher", 7.00));
}
}