package ru.edu.pr08;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class SelfCheck {
    private static int passed = 0;
    private static int failed = 0;

    private static void pass(String n) { passed++; System.out.println("PASS " + n); }
    private static void fail(String n, String r) { failed++; System.out.println("FAIL " + n + " : " + r); }
    
    private static void expectThrow(String n, Runnable r) {
        try { r.run(); fail(n, "no exception"); }
        catch (IllegalArgumentException e) { pass(n); }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== Unit-проверки ПР №11 ===");
        
        ClientParser parser = new ClientParser();
        ClientValidator validator = new ClientValidator();

        // --- Проверки ClientParser (3) ---
        ClientRecord rec = parser.parse("1234567890;Иван;ivan@mail.ru", 2);
        pass("parse: корректная строка");
        expectThrow("parse: мало полей", () -> parser.parse("123;Иван", 3));
        expectThrow("parse: много полей", () -> parser.parse("123;Иван;ivan@mail.ru;extra", 4));

        // --- Проверки ClientValidator (5) ---
        validator.validate(new ClientRecord("1234567890", "Иван", "ivan@mail.ru"));
        pass("validate: ИНН 10 цифр");
        
        validator.validate(new ClientRecord("123456789012", "ООО", "org@mail.ru"));
        pass("validate: ИНН 12 цифр");

        expectThrow("validate: ИНН короткий", () -> validator.validate(new ClientRecord("123", "Иван", "ivan@mail.ru")));
        expectThrow("validate: email без @", () -> validator.validate(new ClientRecord("1234567890", "Иван", "no_at_sign")));
        expectThrow("validate: email пустой", () -> validator.validate(new ClientRecord("1234567890", "Иван", "")));

        // --- Проверки ClientImporter (Data-driven) ---
        System.out.println("\n=== Data-driven (sample.csv) ===");
        ClientImporter importer = new ClientImporter();
        
        try {
            ImportResult result = importer.importFromFile(Path.of("data/sample.csv"));
            
            // Ожидаем, что пройдет 2 (первая и вторая), а остальные 4 упадут
            // (или 3, если считать дубль успешным обновлением)
            if (result.getAccepted() >= 2) pass("importer: accepted >= 2 (получено " + result.getAccepted() + ")"); 
            else fail("importer: accepted >= 2", "получено " + result.getAccepted());
            
            if (result.getRejected() >= 3) pass("importer: rejected >= 3 (получено " + result.getRejected() + ")");
            else fail("importer: rejected >= 3", "получено " + result.getRejected());
            
            List<String> errors = result.getErrors();
            if (errors.size() == result.getRejected()) pass("importer: размер errors == rejected");
            else fail("importer: размер errors == rejected", "errors=" + errors.size());

            if (!errors.isEmpty() && errors.get(0).startsWith("строка")) pass("importer: локализация ошибки (R5)");
            else fail("importer: локализация ошибки (R5)", "нет номера строки");

        } catch (IOException e) {
            fail("importer: IOException", e.getMessage());
        }

        System.out.println("\nИТОГО: passed=" + passed + ", failed=" + failed);
        if (failed > 0) System.exit(1);
    }
}