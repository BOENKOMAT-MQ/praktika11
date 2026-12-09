package ru.edu.pr08;

public class ClientValidator {
    public void validate(ClientRecord r) {
        String inn = r.inn();
        String email = r.email();

        // R3: ИНН 10 или 12 цифр
        if (inn == null || !inn.matches("\\d{10}|\\d{12}")) {
            throw new IllegalArgumentException("ИНН должен содержать 10 или 12 цифр, получено: " + inn);
        }

        // R4: email содержит один @, непустые части слева и справа
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email пустой");
        }
        int atIndex = email.indexOf('@');
        if (atIndex <= 0 || atIndex != email.lastIndexOf('@') || atIndex == email.length() - 1) {
            throw new IllegalArgumentException("Email должен содержать один @ и непустые части");
        }
    }
}