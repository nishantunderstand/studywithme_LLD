package com.assignment.question;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ConnectionPoolImpl implements ConnectionPool {
    public static ConnectionPoolImpl instance;
    private int maxConnections;
    private List<DatabaseConnection> allConnections = new ArrayList<>();

    private Queue<DatabaseConnection> availableConnections = new LinkedList<>();

    private ConnectionPoolImpl(int maxConnections) {
        this.maxConnections = maxConnections;
        initializePool();
    }

    public static synchronized void resetInstance() {
        instance = null;
    }

    @Override
    public synchronized void initializePool() {
        if (!allConnections.isEmpty()) {
            return;
        }

        for (int i = 0; i < maxConnections; i++) {
            DatabaseConnection connection = new DatabaseConnection();

            allConnections.add(connection);
            availableConnections.offer(connection);
        }

    }

    @Override
    public synchronized int getTotalConnectionsCount() {
        return allConnections.size();
    }

    public static synchronized ConnectionPoolImpl getInstance(int maxConnections) {
        if (instance == null) {
            instance = new ConnectionPoolImpl(maxConnections);
        }
        return instance;
    }

    @Override
    public synchronized int getAvailableConnectionsCount() {
        return availableConnections.size();
    }

    @Override
    public synchronized void releaseConnection(DatabaseConnection connection) {

        if (connection == null) {
            return;
        }

        if (allConnections.contains(connection)
                && !availableConnections.contains(connection)) {

            availableConnections.offer(connection);
        }
    }

    @Override
    public synchronized DatabaseConnection getConnection() {

        if (availableConnections.isEmpty()) {
            return null;
        }

        return availableConnections.poll();
    }

}