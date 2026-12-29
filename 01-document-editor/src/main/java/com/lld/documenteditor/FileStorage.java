
package com.lld.documenteditor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileStorage extends Persistence {

    @Override
    public void save(String renderedContent) {

        try {
            Files.writeString(Path.of("document.txt"), renderedContent);
            System.out.println("Document saved to file.");

        } catch (IOException e) {
            System.out.println("Error saving document: " + e.getMessage());
        }
    }
}
