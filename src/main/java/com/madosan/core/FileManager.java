package com.madosan.core;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Optional;
import java.util.List;

import com.madosan.exceptions.InvalidArgumentException;

public class FileManager {

    public static Optional<Path> searchArquive(Path path) {
        validadeIsDirectory(path);

        if (Files.exists(path)) {
            return Optional.of(path);
        }
        return Optional.empty();
    }

    public static List<String> readLines(Path path) throws IOException {
        validadeIsDirectory(path);

        if (!Files.exists(path)) {
            return new ArrayList<>(List.of(""));
        }

        return new ArrayList<>(Files.readAllLines(path));
    }

    private static void validadeIsDirectory(Path path) {
        if (Files.isDirectory(path)) {
            throw new InvalidArgumentException("nanosan: path is not a one file InvalidArgumentException");
        }
    }
}
