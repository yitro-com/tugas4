// Main.java
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Document pdf = new PdfDocument("Laporan Keuangan", 10);
        Document word = new WordDocument("Surat Resmi", 3);

        List<Document> documents = new ArrayList<>();
        documents.add(pdf);
        documents.add(word);

        Printer printer = new Printer();
        printer.printAll(documents);
    }
}
