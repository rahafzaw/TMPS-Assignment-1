package edu.najah.cap.advance.assignments.assignment1.executor;

import edu.najah.cap.advance.assignments.assignment1.connections.Connection;
import edu.najah.cap.advance.assignments.assignment1.job.Job;

public class JobExecutor {
    private final JobStrategyFactory strategyFactory;

    public JobExecutor(JobStrategyFactory strategyFactory) {
        this.strategyFactory = strategyFactory;
    }

    public void executeJob(Job job, Connection connection) {

        if (job == null) {
            System.out.println("[Executor] Job is null, nothing to do.");
            return;
        }

        if (connection == null) {
            System.out.println("[Executor] No connection, skip execution.");
            return;
        }

        JobStrategy strategy = strategyFactory.getStrategy(job.getType());
        if (strategy == null) {
            System.out.println("[Executor] No strategy for type " + job.getType());
            return;
        }

        System.out.printf("[Executor] Executing job %s (%s)%n",
                job.getName(), job.getType());

        strategy.execute(job, connection);

        System.out.printf("[Executor] Finished job %s%n", job.getName());
    }

}