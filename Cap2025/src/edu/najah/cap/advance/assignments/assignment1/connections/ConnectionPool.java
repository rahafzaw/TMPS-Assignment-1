package edu.najah.cap.advance.assignments.assignment1.connections;

import java.util.LinkedList;
import java.util.Queue;

public class ConnectionPool {
    private static final int MAX_CONNECTIONS = 10;
    private final Queue<Connection> availableConnections = new LinkedList<>();
    private int createdCount = 0;

    public ConnectionPool() {
    }
    public synchronized Connection acquire() {
        while (availableConnections.isEmpty() && createdCount >= MAX_CONNECTIONS) {
            try {
                System.out.println("[ConnectionPool] Waiting for available connection...");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Thread interrupted while waiting for a connection", e);
            }
        }
        if (!availableConnections.isEmpty()) {
            Connection c = availableConnections.poll();
            System.out.printf("[ConnectionPool] Reusing connection %s%n", c.getId());
            return c;
        }
        createdCount++;
        Connection newConn = new Connection("Conn-" + createdCount);
        System.out.printf("[ConnectionPool] Creating new connection %s%n", newConn.getId());
        return newConn;
    }

    public synchronized void release(Connection connection) {
        if (connection == null) {
            return;
        }
        availableConnections.offer(connection);
        System.out.printf("[ConnectionPool] Connection %s returned to pool%n", connection.getId());
        notifyAll();
    }
}
