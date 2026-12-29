
package com.lld.documenteditor;

import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class DocumentEditor {

    private List<String> content;
    private String renderedDocument = "";

    public DocumentEditor() {
        content = new ArrayList<>();
    }

    public void addText(String text) {
        content.add(text);
        renderedDocument = "";
    }

    public void addImage(String imagePath) {
        content.add(imagePath);
        renderedDocument = "";
    }

    public String renderDocument() {

        // Return cached content if available
        if (!renderedDocument.isEmpty()) {
            return renderedDocument;
        }

        StringBuilder result = new StringBuilder();

        for (String element : content) {

            if (element.toLowerCase().endsWith(".jpg")
                    || element.toLowerCase().endsWith(".jpeg")
                    || element.toLowerCase().endsWith(".png")) {

                result.append("[Image: ").append(element).append("]");
            } else {
                result.append(element);
            }

            result.append("\n");
        }

        // Store the newly rendered document in cache
        renderedDocument = result.toString();

        return renderedDocument;
    }

    public void saveToFile(String filePath) throws IOException {

        String renderedContent = renderDocument();

        Files.writeString(Path.of(filePath), renderedContent);
    }
}
