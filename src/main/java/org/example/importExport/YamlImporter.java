package org.example.importExport;

import org.example.domain.Operation;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class YamlImporter extends DataImporter {

    @Override
    protected List<Operation> parseData(List<String> raw) {

        System.out.println("Parsing YAML file");

        return new ArrayList<>();

    }

}