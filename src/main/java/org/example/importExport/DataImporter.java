package org.example.importExport;

import org.example.domain.Operation;

import java.util.List;


public abstract class DataImporter {

    public final void importData(String filePath) {

        List<String> rawData = readFile(filePath);

        List<Operation> operations = parseData(rawData);

        saveData(operations);
    }

    protected List<String> readFile(String path) {
        return List.of();
    }

    protected abstract List<Operation> parseData(List<String> raw);

    protected void saveData(List<Operation> operations) {

        System.out.println("Imported operations: " + operations.size());

    }

}
