package com.example.tasktrackingapp.db;

import lombok.Data;

@Data
public class TestSingleton {
    private static TestSingleton instance;

    private TestSingleton() {
    }

    public static TestSingleton getInstance() {
        if (instance == null) {
            instance = new TestSingleton();
            return instance;
        }
        return instance;
    }

}
