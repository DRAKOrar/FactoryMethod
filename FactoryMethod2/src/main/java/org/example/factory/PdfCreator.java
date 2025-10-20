package org.example.factory;

import org.example.documentImpl.PdfDocument;
import org.example.domain.Document;


public class PdfCreator extends DocumentCreator {
    @Override
    protected Document createDocument() {
        return new PdfDocument();
    }
}
