package org.example.factory;

import org.example.documentImpl.ExcelDocument;
import org.example.domain.Document;


public class ExcelCreator extends DocumentCreator {
    @Override
    protected Document createDocument() {
        return new ExcelDocument();
    }
}
