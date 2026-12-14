import java.io.FileOutputStream;

import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

import th.ac.ku.eng.kps.cpe.lab1.model.BookStore;

public class TestBookStore {

    public static void main(String[] args) throws Exception {

        // หนังสือเล่มที่ 1
        BookStore b1 = new BookStore();

        b1.setIsbn("0123456001");
        b1.setTitle("Java For Dummies");
        b1.setAuthor("Tan Ah Teck");
        b1.setCatagory("Programming");
        b1.setYear(2009);
        b1.setEdition((byte) 7);
        b1.setPrice(19.99);

        // หนังสือเล่มที่ 2
        BookStore b2 = new BookStore();

        b2.setIsbn("0123456002");
        b2.setTitle("More Java For Dummies");
        b2.setAuthor("Tan Ah Teck");
        b2.setCatagory("Programming");
        b2.setYear(2008);
        b2.setPrice(25.99);

        // หนังสือเล่มที่ 3
        BookStore b3 = new BookStore();

        b3.setIsbn("0123456010");
        b3.setTitle("The Complete Guide to Fishing");
        b3.setAuthor("Bill Jones");
        b3.setAdditionalAuthors(new String[]{"James Cook", "Mary Turing"});
        b3.setCatagory("Fishing");
        b3.setAdditionalCategories(new String[]{"Leisure"});
        b3.setLanguage("French");
        b3.setYear(2000);
        b3.setEdition((byte) 2);
        b3.setPrice(49.99);

        // รวม Object หนังสือทั้งหมด
        BookStore[] books = {b1, b2, b3};

        // สร้างเอกสาร XML
        Document doc = DocumentHelper.createDocument();

        doc.addComment(" bookstore.xml ");

        Element root = doc.addElement("bookstore");

        // วนสร้าง XML ของหนังสือแต่ละเล่ม
        for (BookStore b : books) {

            Element book = root.addElement("book");

            book.addAttribute("ISBN", b.getIsbn());

            book.addElement("title").addText(b.getTitle());

            book.addElement("author").addText(b.getAuthor());

            // เพิ่มผู้แต่งเพิ่มเติม
            for (String author : b.getAdditionalAuthors()) {
                book.addElement("author").addText(author);
            }

            book.addElement("category").addText(b.getCatagory());

            // เพิ่มหมวดหมู่เพิ่มเติม
            for (String category : b.getAdditionalCategories()) {
                book.addElement("category").addText(category);
            }

            // เพิ่มภาษาเมื่อมีข้อมูล
            if (b.getLanguage() != null) {
                book.addElement("language").addText(b.getLanguage());
            }

            book.addElement("year").addText(String.valueOf(b.getYear()));

            // เพิ่ม Edition เมื่อมีข้อมูล
            if (b.getEdition() != null) {
                book.addElement("edition").addText(String.valueOf(b.getEdition()));
            }

            book.addElement("price").addText(String.valueOf(b.getPrice()));
        }

        // บันทึกเอกสาร XML
        FileOutputStream fos = new FileOutputStream("bookstore.xml");

        OutputFormat format = OutputFormat.createPrettyPrint();
        XMLWriter writer = new XMLWriter(fos, format);

        writer.write(doc);
        writer.flush();
        writer.close();
        fos.close();
    }
}