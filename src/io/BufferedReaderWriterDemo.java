package io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// BufferedReader / BufferedWriter wrap character streams and buffer
// them in memory, which is much faster for line-based text I/O than
// reading/writing one character at a time.
public class BufferedReaderWriterDemo {
    public static void main(String[] args) {
        String path = "buffered_demo.txt";

        // ---- Writing lines ----
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write("Line 1: Business Analyst notes");
            writer.newLine();
            writer.write("Line 2: Fintech project research");
            writer.newLine();
            writer.write("Line 3: Java sample repo");
            System.out.println("Wrote lines to " + path);
        } catch (IOException e) {
            System.out.println("Write failed: " + e.getMessage());
        }

        // ---- Reading lines back ----
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("Read: " + line);
            }
        } catch (IOException e) {
            System.out.println("Read failed: " + e.getMessage());
        }
    }
}
