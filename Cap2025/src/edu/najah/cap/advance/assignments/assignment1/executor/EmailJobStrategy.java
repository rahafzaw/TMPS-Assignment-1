package edu.najah.cap.advance.assignments.assignment1.executor;

import edu.najah.cap.advance.assignments.assignment1.connections.Connection;
import edu.najah.cap.advance.assignments.assignment1.job.Job;

public class EmailJobStrategy implements JobStrategy {
    @Override
    public void execute(Job job, Connection connection) {
        System.out.println("[EmailJob] Sending email using config: " + job.getConfig());
        connection.executeQuery(
                "INSERT INTO email_sent (job, status) VALUES ('" + job.getId() + "', 'SENT')"
        );
    }

}

