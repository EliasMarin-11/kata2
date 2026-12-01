package software.ulpgc.kata2.transform;

import software.ulpgc.kata2.domain.Book;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class BookSummaryCalculator {
    public Map<String, Integer> summarizeByCategory(List<Book> books) {
        if (books == null) {
            throw new IllegalArgumentException("Books list must not be null");
        }
        Map<String, Integer> counts = new TreeMap<>(Comparator.naturalOrder());
        for (Book book : books) {
            counts.merge(book.category(), 1, Integer::sum);
        }
        return Map.copyOf(counts);
    }
}