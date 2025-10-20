package org.example;

import org.example.factory.DocumentCreator;
import org.example.factory.ExcelCreator;
import org.example.factory.PdfCreator;
import org.example.factory.WordCreator;

public class Main {
    public static void main(String[] args) {

        DocumentCreator pdfCreator = new PdfCreator();
        DocumentCreator wordCreator = new WordCreator();
        DocumentCreator excelCreator = new ExcelCreator();

        System.out.println("=== Generando documento PDF ===");
        pdfCreator.manageDocument();

        System.out.println("\n=== Generando documento Word ===");
        wordCreator.manageDocument();

        System.out.println("\n=== Generando documento Excel ===");
        excelCreator.manageDocument();
    }
}