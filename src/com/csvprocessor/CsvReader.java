package com.csvprocessor;

import com.csvprocessor.exception.CsvParseException;
import com.csvprocessor.exception.InvalidRecordException;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {
    private final String filePath;

    public CsvReader(String filePath) {
        this.filePath = filePath;
    }

    public List<CsvRecord> readAll() {
        List<CsvRecord> records = new ArrayList<>();


        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            // Skip header row
            String header = reader.readLine();
            if (header == null) {
                // Empty file, return empty list
                return records;
            }

            String line;
            int lineNumber = 1; // Start counting after header (header was line 1)

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                // Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Parse the line
                parseLine(line, lineNumber, records);
            }

        } catch (FileNotFoundException e) {
            throw new CsvParseException("File not found: " + filePath);
        } catch (IOException e) {
            throw new CsvParseException("Error reading file: " + filePath);
        }

        return records;
    }

    private void parseLine(String line, int lineNumber, List<CsvRecord> records) {
        // Split on commas
        String[] fields = line.split(",", -1); // -1 keeps empty trailing fields

        // Trim whitespace from each field
        for (int i = 0; i < fields.length; i++) {
            fields[i] = fields[i].trim();
        }

        // Check column count (expecting exactly 5 columns: id, name, age, grade, score)
        if (fields.length != 5) {
            System.err.printf("Warning: Line %d has %d columns (expected 5). Skipping line: %s%n",
                    lineNumber, fields.length, line);
            return;
        }

        // Parse individual fields
        try {
            int id = Integer.parseInt(fields[0]);
            String name = fields[1];
            int age = Integer.parseInt(fields[2]);
            String grade = fields[3];
            double score = Double.parseDouble(fields[4]);

            // Create CsvRecord (may throw IllegalArgumentException)
            CsvRecord record = new CsvRecord(id, name, age, grade, score);
            records.add(record);

        } catch (NumberFormatException e) {
            System.err.printf("Warning: Line %d has invalid number format (id, age, or score). Skipping line: %s%n",
                    lineNumber, line);
        } catch (IllegalArgumentException e) {
            throw new InvalidRecordException(e.getMessage(), lineNumber);
        }
    }
}