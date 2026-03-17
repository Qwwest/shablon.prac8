public class PdfExportDecorator extends ReportDecorator {

    public PdfExportDecorator(IReport report) {
        super(report);
    }

    @Override
    public String generate() {
        return "PDF FILE:\n" + report.generate();
    }
}