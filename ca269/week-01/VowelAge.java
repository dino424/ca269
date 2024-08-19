import java.util.Scanner;

public class VowelAge {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        int age = input.nextInt();

        int numvow = 0;
        String isadult = "n adult";

        for(int i = 0; i < name.length(); i++){
            String name2 = name.toLowerCase();
            char[] targets = name2.toCharArray();
            char target = targets[i];
            switch(target){
                case 'a':
                    numvow++;
                    break;
                case 'e':
                    numvow++;
                    break;
                case 'i':
                    numvow++;
                    break;
                case 'o':
                    numvow++;
                    break;
                case 'u':
                    numvow++;
                    break;

            }
        }
        if (age < 18){
            isadult = " minor";
            }


        System.out.println("Hello " +  name +", you have " + numvow + " vowels, and you are a" + isadult);

    }


}
