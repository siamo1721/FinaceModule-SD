package org.example.importExport;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.domain.Operation;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class JsonImporter extends DataImporter {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    protected List<Operation> parseData(List<String> raw) {
        System.out.println("Parsing JSON file");
        try (var stream = getClass().getClassLoader().getResourceAsStream("data/export.json")) {
            if (stream == null) {
                System.out.println("File not found in classpath!");
                return List.of();
            }
            return mapper.readValue(stream, new TypeReference<List<Operation>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            return List.of();
        }
    }
}