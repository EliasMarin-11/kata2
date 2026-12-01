package software.ulpgc.kata2.io.output;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class SummaryWriter {
    public void writeCounts(Map<String, Integer> countsByCategory, OutputStream output) throws IOException {
        if (countsByCategory == null) {
            throw new IllegalArgumentException("Summary map must not be null");
        }
        if (output == null) {
            throw new IllegalArgumentException("OutputStream must not be null");
        }

        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(output, StandardCharsets.UTF_8));
        writer.write("Summary by category:");
        writer.newLine();
        for (Map.Entry<String, Integer> entry : countsByCategory.entrySet()) {
            writer.write("- " + entry.getKey() + ": " + entry.getValue());
            writer.newLine();
        }
        writer.flush();
    }
}