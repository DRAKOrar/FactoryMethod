package org.example.factory;

import org.example.domain.Document;

public abstract class DocumentCreator {

    // Factory Method: cada subclase decidirá qué tipo de documento crear
    protected abstract Document createDocument();

    public void manageDocument() {
        Document doc = createDocument();
        doc.open();
        doc.save();
        doc.close();
    }
}
