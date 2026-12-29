
package com.lld.documenteditor;

public class DocumentRenderer {

    public String render(Document document) {

        StringBuilder result = new StringBuilder();

        for (DocumentElement element : document.getElements()) {
            result.append(element.render());
            result.append("\n");
        }

        return result.toString();
    }
}
