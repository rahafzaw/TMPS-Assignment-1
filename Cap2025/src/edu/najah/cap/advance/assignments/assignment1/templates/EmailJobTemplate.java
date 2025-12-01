package edu.najah.cap.advance.assignments.assignment1.templates;

import edu.najah.cap.advance.assignments.assignment1.job.Job;

public class EmailJobTemplate implements JobPrototype {
    private final String type = "EMAIL";
    private String name;
    private String config;
    private String templateBody;

    public EmailJobTemplate(String name, String config, String templateBody) {
        this.name = name;
        this.config = config;
        this.templateBody = templateBody;
    }

    @Override
    public JobPrototype clonePrototype() {
        return new EmailJobTemplate(name, config, templateBody);
    }

    @Override
    public Job createJobInstance() {
        String id = templateBody + " _ EMAIL-" + System.currentTimeMillis();
        return new Job(id, type, name, config);
    }

}