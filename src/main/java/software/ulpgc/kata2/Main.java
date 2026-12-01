package software.ulpgc.kata2;

import software.ulpgc.kata2.domain.Book;
import software.ulpgc.kata2.io.input.CsvBookLoader;
import software.ulpgc.kata2.io.input.ItemLoader;
import software.ulpgc.kata2.io.output.SummaryWriter;
import software.ulpgc.kata2.transform.BookSummaryCalculator;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        ItemLoader<Book> loader = new CsvBookLoader();
        BookSummaryCalculator calculator = new BookSummaryCalculator();
        SummaryWriter writer = new SummaryWriter();

        try (InputStream input = Main.class.getResourceAsStream("/books.csv")) {
            if (input == null) {
                System.err.println("Error: resource /books.csv not found.");
                return;
            }
            List<Book> books = loader.load(input);
            Map<String, Integer> summary = calculator.summarizeByCategory(books);
            writer.writeCounts(summary, System.out);
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error processing input/output: " + e.getMessage());
        }
    }
}