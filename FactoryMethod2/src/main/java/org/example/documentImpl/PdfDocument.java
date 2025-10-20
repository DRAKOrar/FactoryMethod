package org.example.documentImpl;

import org.example.domain.Document;

public class PdfDocument implements Document {
    @Override
    public void open() {
        System.out.println("📄 Abriendo documento PDF...");
    }

    @Override
    public void save() {
        System.out.println("💾 Guardando documento PDF...");
    }

    @Override
    public void close() {
        System.out.println("❌ Cerrando documento PDF...");
    }
}
