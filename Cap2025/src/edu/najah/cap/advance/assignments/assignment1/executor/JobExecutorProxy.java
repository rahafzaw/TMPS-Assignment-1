package edu.najah.cap.advance.assignments.assignment1.executor;

import edu.najah.cap.advance.assignments.assignment1.connections.Connection;
import edu.najah.cap.advance.assignments.assignment1.connections.ConnectionPool;
import edu.najah.cap.advance.assignments.assignment1.job.Job;
import edu.najah.cap.advance.assignments.assignment1.model.User;

public class JobExecutorProxy {

    private final JobExecutor executor;
    private final ConnectionPool pool;

    public JobExecutorProxy(JobExecutor executor, ConnectionPool pool) {
        this.executor = executor;
        this.pool = pool;
    }

    public void executeJob(Job job) {

        User user = job.getRequestedBy();
        if (user == null) {
            System.out.println("[Proxy] No user provided → execution denied.");
            return;
        }

        if (!user.hasPermission(job.getType())) {
            System.out.println("[Proxy] User does NOT have permission: " + job.getType());
            return;
        }

        long start = System.currentTimeMillis();

        System.out.println("[Proxy] Job started: " + job.getName());
        Connection c = pool.acquire();
        try {
            executor.executeJob(job, c);
        } finally {
            pool.release(c);
            long end = System.currentTimeMillis();
            System.out.println("[Proxy] Job finished in " + (end - start) + "ms");
        }
    }
}
