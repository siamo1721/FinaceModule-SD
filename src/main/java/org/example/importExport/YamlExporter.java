package org.example.importExport;

import org.springframework.stereotype.Component;

@Component
public class YamlExporter implements DataExporter {

    @Override
    public void exportAll(String path) {

        System.out.println("Exporting YAML to " + path);

    }

}