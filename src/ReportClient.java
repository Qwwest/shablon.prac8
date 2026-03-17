public class ReportClient {

    public static void main(String[] args) {

        IReport report = new SalesReport();

        report = new DateFilterDecorator(report, "2026-01-01", "2026-01-02");
        report = new SortingDecorator(report);
        report = new CsvExportDecorator(report);

        System.out.println(report.generate());
    }
}