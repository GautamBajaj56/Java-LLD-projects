
package com.lld.documenteditor;

public class DBStorage extends Persistence {

    @Override
    public void save(String renderedContent) {

        // Simulating database storage for now
        System.out.println("Document saved to database.");
    }
}
