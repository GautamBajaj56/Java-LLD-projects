
package com.lld.documenteditor;

public class Main {

    public static void main(String[] args) {

        // Choose storage implementation
        Persistence persistence = new FileStorage();

        // Create editor
        DocumentEditor editor = new DocumentEditor(persistence);

        // Add elements
        editor.addText("Hello World");
        editor.addImage("photo.png");
        editor.addText("This is my first Document Editor.");

        // Render
        System.out.println("Rendered Document:");
        System.out.println(editor.renderDocument());

        // Save
        editor.save();
    }
}
