package org.example.importExport;

import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class CsvImporter extends DataImporter {

    @Override
    protected List<Operation> parseData(List<String> raw) {
        System.out.println("Parsing CSV file");

        List<Operation> operations = new ArrayList<>();
        try (var stream = getClass().getClassLoader().getResourceAsStream("data/export.csv");
             var reader = new BufferedReader(new InputStreamReader(stream))) {

            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                if (firstLine) { firstLine = false; continue; }
                String[] parts = line.split(",");
                operations.add(new Operation(
                        UUID.fromString(parts[0]),
                        OperationType.valueOf(parts[1]),
                        UUID.fromString(parts[2]),
                        new BigDecimal(parts[3]),
                        LocalDate.parse(parts[4]),
                        parts[5],
                        UUID.fromString(parts[6])
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return operations;
    }

}
