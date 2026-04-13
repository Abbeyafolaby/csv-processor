package com.csvprocessor;

public class CsvRecord {

    private final int id;
    private final String name;
    private final int age;
    private final String grade;
    private final double score;

    public CsvRecord(int id, String name, int age, String grade, double score) {
        if (id <= 0) {
            throw new IllegalArgumentException("Value cannot be negative or zero");
        }
        this.id = id;

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        this.name = name;

        if(age < 16 || age > 100) {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
        this.age = age;

        this.grade = grade;

        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0.0 and 100.0");
        }
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGrade() {
        return grade;
    }

    public double getScore() {
        return score;
    }

    @Override
    public String toString() {
        return getId() + ", " + getName() + ", " + getAge() + ", " + getGrade() + ", " + getScore();
    }

}
