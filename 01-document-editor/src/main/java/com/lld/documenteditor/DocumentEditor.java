
package com.lld.documenteditor;

public class DocumentEditor {

    private Document document;

    public DocumentEditor(Document document) {
        this.document = document;
    }

    public void addText(String text) {
        document.addElement(new TextElement(text));
    }

    public void addImage(String imagePath) {
        document.addElement(new ImageElement(imagePath));
    }
}
