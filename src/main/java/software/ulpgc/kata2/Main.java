package software.ulpgc.kata2;

import software.ulpgc.kata2.domain.Book;
import software.ulpgc.kata2.io.input.CsvBookLoader;
import software.ulpgc.kata2.io.input.ItemLoader;
import software.ulpgc.kata2.io.output.SummaryWriter;
import software.ulpgc.kata2.transform.BookSummaryCalculator;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public class Main {
    private static final String DEFAULT_RESOURCE = "/books.csv";

    public static void main(String[] args) {
        ItemLoader<Book> loader = new CsvBookLoader();
        BookSummaryCalculator calculator = new BookSummaryCalculator();
        SummaryWriter writer = new SummaryWriter();

        try (InputStream input = resolveInputStream(args)) {
            List<Book> books = loader.load(input);
            Map<String, Integer> summary = calculator.summarizeByCategory(books);

            ByteArrayOutputStream memoryOut = new ByteArrayOutputStream();
            writer.writeCounts(summary, memoryOut);
            System.out.print(memoryOut.toString(StandardCharsets.UTF_8));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error processing input/output: " + e.getMessage());
        }
    }

    private static InputStream resolveInputStream(String[] args) throws IOException {
        if (args != null && args.length > 0 && args[0] != null && !args[0].isBlank()) {
            return new FileInputStream(args[0].trim());
        }
        InputStream resource = Main.class.getResourceAsStream(DEFAULT_RESOURCE);
        if (resource == null) {
            throw new IOException("Default resource not found: " + DEFAULT_RESOURCE);
        }
        return resource;
    }
}