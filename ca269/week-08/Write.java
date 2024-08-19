import java.io.*;
import java.lang.*;
import java.util.*;
class Write{
    public static void main(String[] args){
        try {
            BufferedReader in = new BufferedReader(new FileReader("input.txt"));
            BufferedWriter out = new BufferedWriter(new FileWriter("output.txt"));

            String line = in.readLine();
            StringTokenizer tokenize = new StringTokenizer(line);
            int x = Integer.parseInt(tokenize.nextToken());

            
        } catch(Exception E) {
        }
    }
}