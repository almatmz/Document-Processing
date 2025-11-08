package docprocessor;

import java.util.List;
import docprocessor.concrete_elements.*;
import docprocessor.concrete_visitors.*;

public class Main {
    public static void main(String[] args) {
        List<DocumentElement> document = List.of(
                new Paragraph("Portugal's hope rest on Cristiano Ronaldo's shoulders"),
                new Image("ronaldo_goal.jpg", "Ronaldo's legendary goal")
        );

        PrintVisitor printVisitor = new PrintVisitor();
        WordCountVisitor countVisitor = new WordCountVisitor();

        for (DocumentElement e : document) {
            e.accept(printVisitor);
            e.accept(countVisitor);
        }

        System.out.println("\nTotal Word Count: " + countVisitor.getTotalWords());
    }
}
