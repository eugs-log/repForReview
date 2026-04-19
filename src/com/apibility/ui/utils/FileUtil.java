package com.apibility.ui.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class FileUtil {

    public static int numberOfLinesInFile(String path) throws IOException {
        List<String> fileStream = Files.readAllLines(Paths.get(path));
        return fileStream.size();
    }
}
