package edu.najah.cap.advance.assignments.assignment1.executor;

public class JobStrategyFactory {

    public JobStrategy getStrategy(String type) {
        return switch (type.toUpperCase()) {
            case "EMAIL" -> new EmailJobStrategy();
            case "DATA" -> new DataProcessingStrategy();
            case "REPORT" -> new ReportGenerationStrategy();
            default -> throw new IllegalArgumentException("Unknown job type: " + type);
        };
    }
}
