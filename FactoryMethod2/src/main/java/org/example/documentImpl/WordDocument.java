package org.example.documentImpl;

import org.example.domain.Document;

public class WordDocument implements Document {
    @Override
    public void open() {
        System.out.println("📘 Abriendo documento Word...");
    }

    @Override
    public void save() {
        System.out.println("💾 Guardando documento Word...");
    }

    @Override
    public void close() {
        System.out.println("❌ Cerrando documento Word...");
    }
}
