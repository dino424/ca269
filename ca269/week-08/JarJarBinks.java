import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

public class JarJarBinks {
    public static void main(String[] args) {

    List<StarWarsCharacter> charactersList = new ArrayList<>();

    Reader in = new FileReader("characters.csv");

    CSVFormat CSVparser = CSVFormat.Builder.create().setHeader().build();

    Iterable<CSVRecord> records = CSVparser.parse(in);

    for (CSVRecord record : records) {
        StarWarsCharacter character = new StarWarsCharacter();

        System.out.println(record.get("name"));
        character.name = record.get("name");
    }
    }
}
// TODO: Add JavaDoc comments

class StarWarsCharacter {
    String name = "";
    String height = "";
    String mass = "";
    String hairColor = "";
    String skinColor = "";
    String eyeColor = "";
    String birthYear = "";
    String gender = "";
    String homeworld = "";
    String species = "";

    // StarWarsCharacter(String name, String height, String mass, String hairColor, String skinColor, String eyeColor, String birthYear, String gender, String homeworld, String species) {
    //     this.name = name;
    //     this.height = height;
    //     this.mass = mass;
    //     this.hairColor = hairColor;
    //     this.skinColor = skinColor;
    //     this.eyeColor = eyeColor;
    //     this.birthYear = birthYear;
    //     this.gender = gender;
    //     this.homeworld = homeworld;
    //     this.species = species;
    
    // }

    StarWarsCharacter() { }


    // additional constructors go here

    // getters and setters go here

    public String getName(){
        return this.name;
    }

    public String getHeight(){
        return this.height;
    }


    // toString to print character info.
    public String toString(){
        StringBuilder result = new StringBuilder(this.name);

        return result.toString();
    }
}