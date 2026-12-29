
package com.lld.documenteditor;

public class Main {

    public static void main(String[] args) {

        // Create core objects
        Document document = new Document();
        DocumentEditor editor = new DocumentEditor(document);
        DocumentRenderer renderer = new DocumentRenderer();

        // Add elements
        editor.addText("Hello World");
        editor.addImage("photo.png");
        editor.addText("This is my first Document Editor.");

        // Render document
        String renderedContent = renderer.render(document);

        System.out.println("Rendered Document:");
        System.out.println(renderedContent);

        // Save document
        Persistence persistence = new FileStorage();
        persistence.save(renderedContent);
    }
}
