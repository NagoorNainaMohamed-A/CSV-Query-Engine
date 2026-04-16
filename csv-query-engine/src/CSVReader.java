import java.io.*;
import java.util.*;

class CSVReader {
    public static List<Map<String, String>> readCSV(String filePath) throws Exception {
        List<Map<String, String>> data = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filePath));

        String headerLine = br.readLine();
        String[] headers = headerLine.split(",");

        String line;
        while ((line = br.readLine()) != null) {
            String[] values = line.split(",");
            Map<String, String> row = new HashMap<>();

            for (int i = 0; i < headers.length; i++) {
                row.put(headers[i], values[i]);
            }
            data.add(row);
        }
        return data;
    }
}
