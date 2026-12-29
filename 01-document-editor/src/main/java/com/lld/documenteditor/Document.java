
package com.lld.documenteditor;

import java.util.ArrayList;
import java.util.List;

public class Document {

    private List<DocumentElement> elements;

    public Document() {
        elements = new ArrayList<>();
    }

    public void addElement(DocumentElement element) {
        elements.add(element);
    }

    public List<DocumentElement> getElements() {
        return elements;
    }
}
