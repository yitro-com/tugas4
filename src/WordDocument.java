// WordDocument.java
public class WordDocument extends Document {

    public WordDocument(String title, int pages) {
        super(title, pages);
    }

    @Override
    public void print() {
        System.out.println("Mencetak Word Document");
        System.out.println("Judul   : " + title);
        System.out.println("Halaman : " + pages);
        System.out.println("----------------------");
    }
}
