abstract class Item {
    final String name;
    double price;
    int expiryInDays;
}

interface Cooled {
    void setOptimumTemp(int temp);
}
interface Refrigerated extends Cooled {
    void setMinTemp(int temp);
}
interface Frozen extends Refrigerated  {
    void setMaxTemp(int temp);
}

class Milk extends Item implements Refrigerated {
    int minTemp;
    int maxTemp;
    int optimumTemp;

    void setMinTemp(int minTemp) {
        this.minTemp = minTemp;
    }

    void setMaxTemp(int maxTemp) {
        this.maxTemp = maxTemp;
    }

    void setOptimumTemp(int optimumTemp) {
        this.optimumTemp = optimumTemp;
    }
}

class ShopInventory
{
    
}
