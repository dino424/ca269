class Duck {}
class Swan{}
class Heron {}

class GenericFactory<T> {
    private T singleton;
    private int check = 1;

    GenericFactory(T singleton){
        this.singleton = singletonA;
        this.singleton = singletonB;
    }
    public T getNewItem(){
        check = check * -1;
        if 
        return singleton;
    }
    public static void main(String[] args){
        GenericFactory<Duck> DuckFactory = new GenericFactory<Duck> (new Duck());
        GenericFactory<Swan> SwanFactory = new GenericFactory<Swan> (new Swan());
        GenericFactory<Heron> HeronFactory = new GenericFactory<Heron> (new Heron());

        System.out.println(DuckFactory.getNewItem());
        System.out.println(SwanFactory.getNewItem());
        System.out.println(HeronFactory.getNewItem());
    }
}