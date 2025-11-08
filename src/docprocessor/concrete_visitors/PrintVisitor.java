package docprocessor.concrete_visitors;

import docprocessor.DocumentVisitor;
import docprocessor.concrete_elements.*;

public class PrintVisitor implements DocumentVisitor {

    @Override
    public void visit(Paragraph paragraph) {
        System.out.println("Paragraph: " + paragraph.getText());
    }

    @Override
    public void visit(Image image) {
        System.out.println("Image: [path: " + image.getPath() + ", caption: " + image.getCaption() + "]");
    }
}
