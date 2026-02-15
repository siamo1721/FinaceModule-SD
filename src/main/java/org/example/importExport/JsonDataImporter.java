package org.example.importExport;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class JsonDataImporter implements DataImporter {

    @Override
    public void importAll(String path) {

    }
}