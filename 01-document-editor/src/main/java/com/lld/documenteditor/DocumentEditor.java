
package com.lld.documenteditor;

public class DocumentEditor {

    private Document document;
    private Persistence persistence;

    public DocumentEditor(Persistence persistence) {
        this.document = new Document();
        this.persistence = persistence;
    }

    public void addText(String text) {
        document.addElement(new TextElement(text));
    }

    public void addImage(String imagePath) {
        document.addElement(new ImageElement(imagePath));
    }

    public String renderDocument() {
        return document.render();
    }

    public void save() {
        String renderedContent = renderDocument();
        persistence.save(renderedContent);
    }
}
