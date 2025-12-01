package edu.najah.cap.advance.assignments.assignment1.templates;

public class TemplateManager {
    private final JobTemplateRegistry registry = new JobTemplateRegistry();

    public TemplateManager() {
        String emailBody = "Large email template";
        String dataBody = "Large data template";
        String reportBody = "Large report template";

        registry.register("EMAIL", new EmailJobTemplate("DefaultEmail", "default", emailBody));
        registry.register("DATA", new DataProcessingJobTemplate("DefaultData", "default", dataBody));
        registry.register("REPORT", new ReportJobTemplate("DefaultReport", "default", reportBody));
    }

    public JobPrototype getTemplate(String type) {
        return registry.get(type);
    }

}