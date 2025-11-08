package docprocessor;

import docprocessor.concrete_elements.*;

public interface DocumentVisitor {
    void visit(Paragraph paragraph);
    void visit(Image image);
}
