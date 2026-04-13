package com.csvprocessor;

import com.csvprocessor.exception.CsvParseException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== CSV Processor Pipeline Started ===\n");

        try {
            // Step 1: Read the CSV file
            System.out.println("Step 1: Reading CSV file...");
            CsvReader reader = new CsvReader("data/input.csv");
            List<CsvRecord> allRecords = reader.readAll();
            System.out.println("✓ Successfully loaded " + allRecords.size() + " valid records from data/input.csv\n");

            // Step 2: Create processor with all records
            CsvProcessor processor = new CsvProcessor(allRecords);

            // Step 3: Filter records with grade A
            System.out.println("Step 2: Filtering records with grade 'A'...");
            List<CsvRecord> gradeARecords = processor.filterByGrade("A");
            System.out.println("✓ Found " + gradeARecords.size() + " records with grade A:");
            gradeARecords.forEach(record ->
                    System.out.println("  - " + record.getName() + " (ID: " + record.getId() +
                            ", Score: " + record.getScore() + ")"));
            System.out.println();

            // Step 4: Get top 3 scoring records
            System.out.println("Step 3: Getting top 3 scoring records across all grades...");
            List<CsvRecord> top3Records = processor.getTopN(3);
            System.out.println("✓ Top 3 records by score:");
            int rank = 1;
            for (CsvRecord record : top3Records) {
                System.out.printf("  %d. %s (Grade: %s, Score: %.2f)%n",
                        rank++, record.getName(), record.getGrade(), record.getScore());
            }
            System.out.println();

            // Step 5: Get average score
            System.out.println("Step 4: Calculating average score...");
            double averageScore = processor.getAverageScore();
            System.out.printf("✓ Average score across all %d records: %.2f%n%n",
                    allRecords.size(), averageScore);

            // Step 6: Write grade A records to output file with summary
            System.out.println("Step 5: Writing grade A records to output file...");
            CsvWriter writer = new CsvWriter("data/output.csv");
            writer.writeWithSummary(gradeARecords);
            System.out.println("✓ Successfully wrote " + gradeARecords.size() +
                    " grade A records to data/output.csv with summary");

            // Final confirmation
            System.out.println("\n=== Pipeline Completed Successfully! ===");
            System.out.println("\nSummary:");
            System.out.println("  - Total records processed: " + allRecords.size());
            System.out.println("  - Grade A records: " + gradeARecords.size());
            System.out.println("  - Top score: " + (top3Records.isEmpty() ? "N/A" : top3Records.get(0).getScore()));
            System.out.printf("  - Overall average: %.2f%n", averageScore);
            System.out.println("  - Output file: data/output.csv");

        } catch (CsvParseException e) {
            System.err.println("\n❌ FATAL ERROR: " + e.getMessage());
            System.err.println("The application cannot continue due to a critical file error.");
        } catch (Exception e) {
            System.err.println("\n❌ UNEXPECTED ERROR: " + e.getMessage());
            System.err.println("Please check your data and try again.");
            e.printStackTrace();
        }
    }
}