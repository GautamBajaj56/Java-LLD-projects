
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

    public String render() {

        StringBuilder result = new StringBuilder();

        for (DocumentElement element : elements) {
            result.append(element.render());
            result.append("\n");
        }

        return result.toString();
    }
}
