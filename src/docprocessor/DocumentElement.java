package docprocessor;

public interface DocumentElement {
    void accept(DocumentVisitor visitor);
}
