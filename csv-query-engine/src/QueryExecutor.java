import java.util.*;

class QueryExecutor {
    public static void execute(List<Map<String, String>> data, Query q) {
        for (Map<String, String> row : data) {

            if (q.conditionColumn != null) {
                String val = row.get(q.conditionColumn);

                if (q.operator.equals(">")) {
                    if (Integer.parseInt(val) <= Integer.parseInt(q.value)) continue;
                }
            }

            for (String col : q.columns) {
                System.out.print(row.get(col) + " ");
            }
            System.out.println();
        }
    }
}
