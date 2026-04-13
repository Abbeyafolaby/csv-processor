package com.csvprocessor;

import com.csvprocessor.exception.CsvParseException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvWriter {
    private final String filePath;

    public CsvWriter(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Writes a list of CsvRecord objects to a CSV file
     * @param records List of records to write
     * @throws CsvParseException if any IOException occurs during writing
     */
    public void write(List<CsvRecord> records) {
        if (records == null) {
            throw new CsvParseException("Records list cannot be null");
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // Write header
            writer.write("id,name,age,grade,score");
            writer.newLine();

            // Write each record
            for (CsvRecord record : records) {
                String line = String.format("%d,%s,%d,%s,%.2f",
                        record.getId(),
                        record.getName(),
                        record.getAge(),
                        record.getGrade(),
                        record.getScore());
                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            throw new CsvParseException("Error writing to file: " + filePath + " - " + e.getMessage());
        }
    }

    /**
     * Writes records to CSV file with a summary line at the end
     * @param records List of records to write
     * @throws CsvParseException if any IOException occurs during writing
     */
    public void writeWithSummary(List<CsvRecord> records) {
        if (records == null) {
            throw new CsvParseException("Records list cannot be null");
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // Write header
            writer.write("id,name,age,grade,score");
            writer.newLine();

            // Write each record
            for (CsvRecord record : records) {
                String line = String.format("%d,%s,%d,%s,%.2f",
                        record.getId(),
                        record.getName(),
                        record.getAge(),
                        record.getGrade(),
                        record.getScore());
                writer.write(line);
                writer.newLine();
            }

            // Calculate summary statistics using stream
            int recordCount = records.size();
            double averageScore = records.stream()
                    .mapToDouble(CsvRecord::getScore)
                    .average()
                    .orElse(0.0);

            // Write summary lines
            writer.newLine(); // Add a blank line before summary for readability
            writer.write(String.format("summary: %d records written, average score: %.2f",
                    recordCount, averageScore));
            writer.newLine();

        } catch (IOException e) {
            throw new CsvParseException("Error writing to file: " + filePath + " - " + e.getMessage());
        }
    }
}