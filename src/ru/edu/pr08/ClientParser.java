package ru.edu.pr08;

public class ClientParser {
    public ClientRecord parse(String line, int lineNumber) {
        String[] parts = line.split(";", -1);
        if (parts.length != 3) {
            throw new IllegalArgumentException("строка " + lineNumber + ": ожидается 3 поля, получено " + parts.length);
        }
        return new ClientRecord(parts[0], parts[1], parts[2]);
    }
}