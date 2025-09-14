package org.example.service;

import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.sax.BodyContentHandler;
import org.example.utils.FileUtils;
import org.springframework.stereotype.Service;
import org.xml.sax.SAXException;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;

@Service
public class ApplicationService {
    public String readFile() throws Exception {
        File file = FileUtils.readFile();

        Tika tika = new Tika();
        String cvContent = tika.parseToString(file);
        AiService.getEssentialData(cvContent);

        return tika.parseToString(file);
    }

}
