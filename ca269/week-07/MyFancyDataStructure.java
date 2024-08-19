import java.io.*;
import java.lang.*;
import java.util.*;

class Value implements Comparable<Value>{
    private final int value;
    private static boolean SORT_LOWER;
    public int getValue(){
        return this.value;
    }
    Value(int value){
        this.value = value;
    }
    public String toString(){
        return Integer.toString(this.value);
    }

    static public boolean isSortLower(){
        return Value.SORT_LOWER == true;
    }
    static public boolean isSortHigher(){
        return Value.SORT_LOWER == false;
    }

    static public void setSortLower(){
        Value.SORT_LOWER = true;
    }
    static public void setSortHigher(){
        Value.SORT_LOWER = false;
    }

    public int compareTo(Value value){
        if(Value.isSortLower() == true){
            return Integer.compare(this.value, value.value);
        }else{
            return Integer.compare(value.value, this.value);
        }
    }


}

class PreferLowerValues implements Comparator<Value>{

    public int compare(Value value1, Value value2){
        return Integer.compare(value1.getValue(), value2.getValue());
    }

}

class PreferHigherValues implements Comparator<Value>{
    public int compare(Value value1, Value value2){
        return Integer.compare(value2.getValue(), value1.getValue());
    }
}

class MyFancyDataStructure{
    public static void main(String[] args){
        List<Value> list = Arrays.asList(
        new Value(2), new Value(3), new Value(1));

        Value.setSortLower();
        Collections.sort(list);
        System.out.println(list);

        Value.setSortHigher();
        Collections.sort(list);
        System.out.println(list);
    }
}