import java.io.File;
import java.util.Iterator;

import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

public class ReadXML {

    public static void main(String[] args) throws Exception {

        File xml = new File("simple.xml");
        SAXReader reader = new SAXReader();
        Document doc = reader.read(xml);
        Element root = doc.getRootElement();

        Iterator<Element> i = root.elements().iterator();

        while (i.hasNext()) {

            Element e = i.next();

            System.out.println(e.getPath());
            System.out.println(e.getName());
            System.out.println(e.getData());
        }
    }
}