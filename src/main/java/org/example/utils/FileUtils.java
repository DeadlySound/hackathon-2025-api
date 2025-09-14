package org.example.utils;

import java.io.File;

public class FileUtils {

    private static final String APPLICATIONS_PATH = "applications/";
    private static final String EXAMPLE_1 = "1.pdf";


    public static File readFile(){
        File file = new File(APPLICATIONS_PATH + EXAMPLE_1);
        System.out.println(file.exists());
        System.out.println(file.getAbsoluteFile());
        return new File(APPLICATIONS_PATH + EXAMPLE_1);
    }
}
