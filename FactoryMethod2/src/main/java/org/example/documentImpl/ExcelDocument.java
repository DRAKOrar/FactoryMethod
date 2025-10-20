package org.example.documentImpl;

import org.example.domain.Document;

public class ExcelDocument implements Document {
    @Override
    public void open() {
        System.out.println("📊 Abriendo hoja de cálculo Excel...");
    }

    @Override
    public void save() {
        System.out.println("💾 Guardando hoja de cálculo Excel...");
    }

    @Override
    public void close() {
        System.out.println("❌ Cerrando hoja de cálculo Excel...");
    }
}
