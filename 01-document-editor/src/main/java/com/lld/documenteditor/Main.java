
package com.lld.documenteditor;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        DocumentEditor editor = new DocumentEditor();

        // Adding document elements
        editor.addText("Hello World");
        editor.addImage("photo.png");
        editor.addText("This is my first Document Editor.");

        // First render
        String renderedContent = editor.renderDocument();

        System.out.println("First Render:");
        System.out.println(renderedContent);

        // Second render - should use cached content
        System.out.println("Second Render (Cached):");
        System.out.println(editor.renderDocument());

        // Modify document after rendering
        editor.addText("This text was added later.");

        // Third render - cache should be invalidated
        System.out.println("Third Render (After Modification):");
        System.out.println(editor.renderDocument());

        // Save document
        try {
            editor.saveToFile("output.txt");
            System.out.println("Document saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving document: " + e.getMessage());
        }
    }
}
