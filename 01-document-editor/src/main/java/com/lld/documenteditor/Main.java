
package com.lld.documenteditor;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        DocumentEditor editor = new DocumentEditor();

        // Adding document elements
        editor.addText("Hello World");
        editor.addImage("photo.png");
        editor.addText("This is my first Document Editor.");

        // Render document
        String renderedContent = editor.renderDocument();

        System.out.println("Rendered Document:");
        System.out.println(renderedContent);

        // Save document
        try {
            editor.saveToFile("output.txt");
            System.out.println("Document saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving document: " + e.getMessage());
        }
    }
}
