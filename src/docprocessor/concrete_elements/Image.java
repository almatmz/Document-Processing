package docprocessor.concrete_elements;

import docprocessor.DocumentElement;
import docprocessor.DocumentVisitor;

public class Image implements DocumentElement {
    private final String path;
    private final String caption;

    public Image(String path, String caption) {
        this.path = path;
        this.caption = caption;
    }

    public String getPath() {
        return path;
    }

    public String getCaption() {
        return caption;
    }

    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }
}
