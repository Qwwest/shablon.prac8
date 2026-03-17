import java.util.*;

public class SortingDecorator extends ReportDecorator {

    public SortingDecorator(IReport report) {
        super(report);
    }

    @Override
    public String generate() {
        List<String> list = new ArrayList<>(Arrays.asList(report.generate().split("\n")));
        Collections.sort(list);
        return String.join("\n", list);
    }
}