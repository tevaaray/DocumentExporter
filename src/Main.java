// Client class that demonstrates the Factory Method pattern
public class Main {
    public static void main(String[] args) {
        // Declare exporter reference (Creator type)
        DocumentExporter exporter;

        // Use PDFExporter
        exporter = new PDFExporter();
        exporter.exportDocument(); // internally creates and exports PDF

        // Use WordExporter
        exporter = new WordExporter();
        exporter.exportDocument(); // internally creates and exports Word

        // Use ExcelExporter
        exporter = new ExcelExporter();
        exporter.exportDocument(); // internally creates and exports Excel
    }
}
