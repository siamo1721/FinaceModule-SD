package org.example.importExport;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class JsonExporter implements DataExporter {


    @Override
    public void exportAll(String path) {
        System.out.println("Exporting JSON to " + path);

    }
}
