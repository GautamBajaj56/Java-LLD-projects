
package com.lld.documenteditor;

import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;


public class DocumentEditor {

    private List<String> content;

    public DocumentEditor() {
        content = new ArrayList<>();
    }

    public void addText(String text) {
        content.add(text);
    }

    public void addImage(String imagePath) {
        content.add(imagePath);
    }

    public String renderDocument() {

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

        return result.toString();
    }

    public void saveToFile(String filePath) throws IOException {

        String renderedContent = renderDocument();

        Files.writeString(Path.of(filePath), renderedContent);
    }
}
