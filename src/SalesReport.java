import java.util.*;

public class SalesReport implements IReport {

    private List<String> data;

    public SalesReport() {
        data = new ArrayList<>();
        data.add("2026-01-01: 1000");
        data.add("2026-01-02: 2000");
        data.add("2026-01-03: 1500");
    }

    @Override
    public String generate() {
        return String.join("\n", data);
    }

    public List<String> getData() {
        return data;
    }
}