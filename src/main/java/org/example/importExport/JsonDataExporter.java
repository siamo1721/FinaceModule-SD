package org.example.importExport;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class JsonDataExporter implements DataExporter {


    @Override
    public void exportAll(String path) {

    }
}
