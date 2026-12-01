package software.ulpgc.kata2;

import software.ulpgc.kata2.domain.Book;
import software.ulpgc.kata2.io.input.CsvBookLoader;
import software.ulpgc.kata2.io.input.ItemLoader;
import software.ulpgc.kata2.io.output.SummaryWriter;
import software.ulpgc.kata2.transform.BookSummaryCalculator;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public class Main {
    private static final String DEFAULT_RESOURCE = "/books.csv";
    private static final String IN_MEMORY_CSV = """
            title,author,category,pages
            Domain-Driven Design,Eric Evans,Software,560
            Designing Data-Intensive Applications,Martin Kleppmann,Data,616
            Refactoring,Martin Fowler,Software,448
            """;

    public static void main(String[] args) {
        ItemLoader<Book> loader = new CsvBookLoader();
        BookSummaryCalculator calculator = new BookSummaryCalculator();
        SummaryWriter writer = new SummaryWriter();

        try (InputStream input = resolveInputStream(args)) {
            List<Book> books = loader.load(input);
            Map<String, Integer> summary = calculator.summarizeByCategory(books);

            ByteArrayOutputStream summaryBuffer = new ByteArrayOutputStream();
            writer.writeCounts(summary, summaryBuffer);
            System.out.print(summaryBuffer.toString(StandardCharsets.UTF_8));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error processing input/output: " + e.getMessage());
        }
    }

    private static InputStream resolveInputStream(String[] args) throws IOException {
        if (args != null && args.length > 0 && args[0] != null && !args[0].isBlank()) {
            String modeOrPath = args[0].trim();
            if ("--memory".equalsIgnoreCase(modeOrPath)) {
                return new ByteArrayInputStream(IN_MEMORY_CSV.getBytes(StandardCharsets.UTF_8));
            }
            return new FileInputStream(modeOrPath);
        }
        InputStream resource = Main.class.getResourceAsStream(DEFAULT_RESOURCE);
        if (resource == null) {
            throw new IOException("Default resource not found: " + DEFAULT_RESOURCE);
        }
        return resource;
    }
}