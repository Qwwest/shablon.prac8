import java.util.*;
import java.util.stream.Collectors;

public class DateFilterDecorator extends ReportDecorator {

    private String startDate;
    private String endDate;

    public DateFilterDecorator(IReport report, String startDate, String endDate) {
        super(report);
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Override
    public String generate() {
        String[] lines = report.generate().split("\n");

        List<String> filtered = Arrays.stream(lines)
                .filter(line -> {
                    String date = line.split(":")[0];
                    return date.compareTo(startDate) >= 0 && date.compareTo(endDate) <= 0;
                })
                .collect(Collectors.toList());

        return String.join("\n", filtered);
    }
}