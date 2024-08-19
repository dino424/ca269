import java.util.Scanner;
import java.util.Arrays;

class Duck {
        public static void main(String[] args){
        DuckSingleton D = new DuckSingleton(new Duck());
        Duck d1 = D.getItem();
        Duck d2 = D.getItem();
        System.out.println(d1 == d2);
    }
 }

class DuckSingleton {
    private Duck duck;
    DuckSingleton(Duck duck) {
        this.duck = duck; // set the single duck at creation time
    }
    public Duck getItem() {
        return this.duck; // always return the SAME duck
    }

    // main()
    // DuckSingleton D = new DuckSingleton(new Duck());
    // Duck d1 = D.getItem();
    // Duck d2 = D.getItem();
    // System.out.println(d1 == d2); ---> should be true
}