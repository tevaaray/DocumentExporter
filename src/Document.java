// Factory Method: Document Exporter

// Product interface
interface Document {
    void export(); // every document knows how to export itself
}

// Concrete Products
class PDFDocument implements Document {
    @Override
    public void export() {
        System.out.println("Exporting document as PDF file...");
    }
}

class WordDocument implements Document {
    @Override
    public void export() {
        System.out.println("Exporting document as Word file...");
    }
}

class ExcelDocument implements Document {
    @Override
    public void export() {
        System.out.println("Exporting document as Excel file...");
    }
}

// Creator abstract class
abstract class DocumentExporter {
    // Factory Method
    public abstract Document createDocument();

    // Common logic that uses the product returned by the factory method
    public void exportDocument() {
        Document doc = createDocument();
        System.out.println("Starting export process...");
        doc.export();
        System.out.println("Export finished!");
    }
}

// Concrete Creators
class PDFExporter extends DocumentExporter {
    @Override
    public Document createDocument() {
        return new PDFDocument();
    }
}

class WordExporter extends DocumentExporter {
    @Override
    public Document createDocument() {
        return new WordDocument();
    }
}

class ExcelExporter extends DocumentExporter {
    @Override
    public Document createDocument() {
        return new ExcelDocument();
    }
}


