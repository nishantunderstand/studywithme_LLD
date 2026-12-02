package com.assignment.question;

import java.io.BufferedWriter;
import java.io.FileWriter;

import javax.management.RuntimeErrorException;

import org.springframework.boot.logging.LogLevel;

import jakarta.persistence.criteria.CriteriaBuilder.In;

public class LoggerImpl implements Logger {
    private static volatile LoggerImpl INSTANCE;

    private LoggerImpl() {
    }

    private String logFile;
    private BufferedWriter writer;
    private boolean closed = false;

    @Override
    public synchronized void log(LogLevel level, String message) {
        if (closed) {
            throw new IllegalStateException("Logger is closed");
        }

        try {
            if (writer == null) {
                throw new IllegalStateException("Log File is Not Configured");
            }
            writer.write(message);
            writer.newLine();
        } catch (Exception ex) {
            throw new RuntimeException("Failed to write", ex);
        }
    }

    @Override
    public synchronized void setLogFile(String filePath) {
        if (closed) {
            throw new IllegalStateException("Logger is closed");
        }

        try{
            if(writer!=null){
                writer.close();
            }
            this.logFile = filePath;
            this.writer =  new BufferedWriter(new FileWriter(filePath,true));
        }catch(Exception ex){
            throw new RuntimeException("Failed to Configure",ex);
        }
    }

    @Override
    public String getLogFile() {
        return logFile;
    }

    @Override
    public synchronized void flush() {
        try{
            if(writer!=null){
                writer.flush();
            }
        }catch(Exception ex){
            throw new RuntimeException("Failed to Configure",ex);
        }
    }

    @Override
    public synchronized void close() {
        try{
            if(writer!=null){
                writer.close();
                writer = null;
            }
            closed = true;
        }catch(Exception ex){
            throw new RuntimeException("Failed to Configure",ex);
        }
    }

    // Double Checking Lock || Singleton One

    public static LoggerImpl getInstance() {
        if (INSTANCE == null) {
            synchronized (LoggerImpl.class) {
                if (INSTANCE == null) {
                    INSTANCE = new LoggerImpl();
                }
            }
        }

        return INSTANCE;
    }

    // Reset One || Singleton One
    public static void resetInstance() {
        if(INSTANCE!=null){
            INSTANCE.close();
            INSTANCE = null;
        }
    }
}