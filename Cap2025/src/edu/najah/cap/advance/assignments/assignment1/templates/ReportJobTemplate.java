package edu.najah.cap.advance.assignments.assignment1.templates;

import edu.najah.cap.advance.assignments.assignment1.job.Job;

public class ReportJobTemplate implements JobPrototype {
    private final String type = "REPORT";
    private String name;
    private String config;
    private String templateBody;

    public ReportJobTemplate(String name, String config, String templateBody) {
        this.name = name;
        this.config = config;
        this.templateBody = templateBody;
    }

    @Override
    public JobPrototype clonePrototype() {
        return new ReportJobTemplate(name, config, templateBody);
    }

    @Override
    public Job createJobInstance() {
        String id = templateBody + " _ REPORT-" + System.currentTimeMillis();
        return new Job(id, type, name, config);
    }

}