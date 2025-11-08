package docprocessor.concrete_visitors;

import docprocessor.DocumentVisitor;
import docprocessor.concrete_elements.*;

public class WordCountVisitor implements DocumentVisitor {
    private int totalWords = 0;

    @Override
    public void visit(Paragraph paragraph) {
        totalWords += paragraph.getText().split("\\s+").length;
    }

    @Override
    public void visit(Image image) {
        totalWords += image.getCaption().split("\\s+").length;
    }

    public int getTotalWords() {
        return totalWords;
    }
}
