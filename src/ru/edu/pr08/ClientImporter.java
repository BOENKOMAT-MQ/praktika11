package ru.edu.pr08;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClientImporter {
    
    public ImportResult importFromFile(Path path) throws IOException {
        // R7: Ошибка открытия файла
        if (!Files.exists(path)) {
            throw new IOException("Файл не найден: " + path);
        }

        int accepted = 0;
        int rejected = 0;
        List<String> errors = new ArrayList<>();
        
        // Для варианта 3: сохранение уникальных ИНН
        Map<String, ClientRecord> clients = new HashMap<>();
        
        ClientParser parser = new ClientParser();
        ClientValidator validator = new ClientValidator();

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            int lineNumber = 0;
            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                
                // R1: Пропускаем заголовок
                if (lineNumber == 1 && line.startsWith("inn;name;email")) continue;
                
                // Игнорируем пустые строки и комментарии
                if (line.trim().isEmpty() || line.startsWith("#")) continue;

                try {
                    // R2, R3, R4: Разбор и валидация
                    ClientRecord record = parser.parse(line, lineNumber);
                    validator.validate(record);
                    
                    // R8 (Вариант 3): Обновление дубликата
                    if (clients.containsKey(record.inn())) {
                        clients.put(record.inn(), record); // Обновляем данные
                        accepted++; // Дубль засчитывается как успешно обработанный (обновленный)
                    } else {
                        clients.put(record.inn(), record);
                        accepted++;
                    }
                    
                } catch (IllegalArgumentException e) {
                    // R5, R6: Локализация ошибки и продолжение импорта
                    rejected++;
                    errors.add("строка " + lineNumber + ": " + e.getMessage());
                }
            }
        }
        
        return new ImportResult(accepted, rejected, errors);
    }
}