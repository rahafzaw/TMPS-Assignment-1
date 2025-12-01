package edu.najah.cap.advance.assignments.assignment1;

import edu.najah.cap.advance.assignments.assignment1.connections.ConnectionPool;
import edu.najah.cap.advance.assignments.assignment1.executor.JobExecutor;
import edu.najah.cap.advance.assignments.assignment1.executor.JobExecutorProxy;
import edu.najah.cap.advance.assignments.assignment1.executor.JobStrategyFactory;
import edu.najah.cap.advance.assignments.assignment1.job.Job;
import edu.najah.cap.advance.assignments.assignment1.model.User;
import edu.najah.cap.advance.assignments.assignment1.templates.TemplateManager;

import java.util.Arrays;

public class MainApp {
    public static void main(String[] args) {

        System.out.println("=== TMPS App with ConnectionPool + Proxy + Strategy + Prototype ===");

        ConnectionPool pool = new ConnectionPool();

        JobStrategyFactory strategyFactory = new JobStrategyFactory();
        JobExecutor realExecutor = new JobExecutor(strategyFactory);

        JobExecutorProxy executor = new JobExecutorProxy(realExecutor, pool);

        TemplateManager tm = new TemplateManager();

        User alice = new User("alice", Arrays.asList("EMAIL", "REPORT"));

        System.out.println("\n--- Create REPORT job ---");
        Job reportJob = tm.getTemplate("REPORT").createJobInstance();
        reportJob.setRequestedBy(alice);

        System.out.println("\n--- Execute REPORT job ---");
        executor.executeJob(reportJob);

        System.out.println("\n--- Create EMAIL job ---");
        Job emailJob = tm.getTemplate("EMAIL").createJobInstance();
        emailJob.setRequestedBy(alice);

        System.out.println("\n--- Execute EMAIL job ---");
        executor.executeJob(emailJob);
    }
}
