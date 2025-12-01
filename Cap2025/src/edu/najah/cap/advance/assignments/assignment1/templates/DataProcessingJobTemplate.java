package edu.najah.cap.advance.assignments.assignment1.templates;

import edu.najah.cap.advance.assignments.assignment1.job.Job;

public class DataProcessingJobTemplate implements JobPrototype {
    private final String type = "DATA";
    private String name;
    private String config;
    private String templateBody;

    public DataProcessingJobTemplate(String name, String config, String templateBody) {
        this.name = name;
        this.config = config;
        this.templateBody = templateBody;
    }

    @Override
    public JobPrototype clonePrototype() {
        return new DataProcessingJobTemplate(name, config, templateBody);
    }

    @Override
    public Job createJobInstance() {
        String id = templateBody + " _ DATA-" + System.currentTimeMillis();
        return new Job(id, type, name, config);
    }

}