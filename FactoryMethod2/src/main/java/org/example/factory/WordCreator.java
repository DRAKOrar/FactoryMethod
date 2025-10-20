package org.example.factory;

import org.example.documentImpl.WordDocument;
import org.example.domain.Document;


public class WordCreator extends DocumentCreator {
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}
