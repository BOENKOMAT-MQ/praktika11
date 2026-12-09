package ru.edu.pr08;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImportResult {
    private final int accepted;
    private final int rejected;
    private final List<String> errors;

    public ImportResult(int accepted, int rejected, List<String> errors) {
        this.accepted = accepted;
        this.rejected = rejected;
        this.errors = new ArrayList<>(errors);
    }

    public int getAccepted() { return accepted; }
    public int getRejected() { return rejected; }
    public List<String> getErrors() { return Collections.unmodifiableList(errors); }
}