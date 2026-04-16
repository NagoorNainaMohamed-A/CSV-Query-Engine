import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        List<Map<String, String>> data = CSVReader.readCSV("data/sample.csv");

        System.out.println("Enter Query:");
        String queryStr = sc.nextLine();

        Query q = QueryParser.parse(queryStr);
        QueryExecutor.execute(data, q);
    }
}
