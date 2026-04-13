package com.csvprocessor;

import java.util.List;
import java.util.stream.Collectors;

public class CsvProcessor {
    private final List<CsvRecord> records;

    public CsvProcessor(List<CsvRecord> records) {
        this.records = records;
    }

    /**
     * Returns records matching the given grade
     * @param grade The grade to filter by (e.g., "A", "B", "C", etc.)
     * @return List of records with matching grade
     */
    public List<CsvRecord> filterByGrade(String grade) {
        if (records == null || records.isEmpty()) {
            return List.of();
        }

        return records.stream()
                .filter(record -> record.getGrade().equals(grade))
                .collect(Collectors.toList());
    }

    /**
     * Returns records with score ≥ minScore
     * @param minScore Minimum score threshold
     * @return List of records with score greater than or equal to minScore
     */
    public List<CsvRecord> filterByMinScore(double minScore) {
        if (records == null || records.isEmpty()) {
            return List.of();
        }

        return records.stream()
                .filter(record -> record.getScore() >= minScore)
                .collect(Collectors.toList());
    }

    /**
     * Returns records sorted by score
     * @param ascending true for ascending order (lowest to highest), false for descending (highest to lowest)
     * @return New sorted list of records
     */
    public List<CsvRecord> sortByScore(boolean ascending) {
        if (records == null || records.isEmpty()) {
            return List.of();
        }

        if (ascending) {
            return records.stream()
                    .sorted((r1, r2) -> Double.compare(r1.getScore(), r2.getScore()))
                    .collect(Collectors.toList());
        } else {
            return records.stream()
                    .sorted((r1, r2) -> Double.compare(r2.getScore(), r1.getScore()))
                    .collect(Collectors.toList());
        }
    }

    /**
     * Returns average score across all records
     * @return Average score, or 0.0 if no records exist
     */
    public double getAverageScore() {
        if (records == null || records.isEmpty()) {
            return 0.0;
        }

        return records.stream()
                .mapToDouble(CsvRecord::getScore)
                .average()
                .orElse(0.0);
    }

    /**
     * Returns the N highest-scoring records
     * @param n Number of top records to return
     * @return List of top N records sorted by score descending (highest first)
     */
    public List<CsvRecord> getTopN(int n) {
        if (records == null || records.isEmpty()) {
            return List.of();
        }

        if (n <= 0) {
            return List.of();
        }

        return records.stream()
                .sorted((r1, r2) -> Double.compare(r2.getScore(), r1.getScore())) // Sort descending
                .limit(n)
                .collect(Collectors.toList());
    }
}