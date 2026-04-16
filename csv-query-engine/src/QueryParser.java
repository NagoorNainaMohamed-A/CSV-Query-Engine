import java.util.*;

class QueryParser {
    public static Query parse(String queryStr) {
        Query q = new Query();

        String[] parts = queryStr.split("WHERE");
        String selectPart = parts[0].replace("SELECT", "").trim();
        q.columns = Arrays.asList(selectPart.split(","));

        if (parts.length > 1) {
            String[] cond = parts[1].trim().split(" ");
            q.conditionColumn = cond[0];
            q.operator = cond[1];
            q.value = cond[2];
        }

        return q;
    }
}
