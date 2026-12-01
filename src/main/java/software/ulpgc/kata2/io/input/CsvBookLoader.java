package software.ulpgc.kata2.io.input;

import software.ulpgc.kata2.domain.Book;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvBookLoader implements ItemLoader<Book> {
    private static final String SEPARATOR = ",";
    private static final String EXPECTED_HEADER = "title,author,category,pages";

    @Override
    public List<Book> load(InputStream input) throws IOException {
        if (input == null) {
            throw new IllegalArgumentException("InputStream must not be null");
        }

        List<Book> books = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
            String header = reader.readLine();
            if (header == null || header.isBlank()) {
                throw new IllegalArgumentException("Input stream is empty or missing header");
            }
            if (!header.trim().equals(EXPECTED_HEADER)) {
                throw new IllegalArgumentException("Unexpected CSV header: " + header.trim());
            }

            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    continue;
                }
                books.add(parseLine(line, lineNumber));
            }
        }
        return List.copyOf(books);
    }

    private Book parseLine(String line, int lineNumber) {
        String[] parts = line.split(SEPARATOR, -1);
        if (parts.length != 4) {
            throw new IllegalArgumentException("Malformed row at line " + lineNumber + ": expected 4 columns");
        }
        try {
            int pages = Integer.parseInt(parts[3].trim());
            return new Book(parts[0], parts[1], parts[2], pages);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid pages number at line " + lineNumber + ": " + parts[3].trim(), e);
        }
    }
}