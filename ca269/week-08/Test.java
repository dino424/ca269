import org.apache.commons.csv.CSVRecord;
import org.apache.commons.csv.CSVFormat;
import java.io.FileReader;
import java.io.Reader;
public class Test{
    public static void main(String[] args) {
        try{
            Reader in = new FileReader("//users//student//ezed2//ca269//week-08//test.csv");
            CSVFormat CSVparser = CSVFormat.Builder.create().setHeader().build();
            Iterable<CSVRecord> records = CSVparser.parse(in);
            for (CSVRecord record : records) {
                System.out.println(record.get("id"));
                System.out.println(record.get("name"));
                System.out.println(record.get("misc"));
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}