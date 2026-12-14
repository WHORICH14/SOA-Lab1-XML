import java.io.File;
import java.util.List;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Node;
import org.dom4j.io.SAXReader;

public class SearchXML {

    public static void main(String[] args) {

        try {
            File inputFile = new File("student.xml");
            SAXReader reader = new SAXReader();
            Document document = reader.read(inputFile);

            System.out.println("Root element : " +
                    document.getRootElement().getName());

            List<Node> nodes =
                    document.selectNodes("/class/student[@rollno = '493']");

            System.out.println("----------------------------");

            for (Node node : nodes) {

                System.out.println("Current Element : " + node.getName());

                System.out.println("Student roll no : "
                        + node.valueOf("@rollno"));

                System.out.println("First Name : "
                        + node.selectSingleNode("firstname").getText());

                System.out.println("Last Name : "
                        + node.selectSingleNode("lastname").getText());

                System.out.println("Nickname : "
                        + node.selectSingleNode("nickname").getText());

                System.out.println("Marks : "
                        + node.selectSingleNode("marks").getText());
            }

        } catch (DocumentException e) {
            e.printStackTrace();
        }
    }
}