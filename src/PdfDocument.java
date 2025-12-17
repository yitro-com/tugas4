// PdfDocument.java
public class PdfDocument extends Document {

    public PdfDocument(String title, int pages) {
        super(title, pages);
    }

    @Override
    public void print() {
        System.out.println("Mencetak PDF");
        System.out.println("Judul   : " + title);
        System.out.println("Halaman : " + pages);
        System.out.println("----------------------");
    }
}
