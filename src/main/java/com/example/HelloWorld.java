package com.example;

public final class HelloWorld {
    private HelloWorld() {
    }

    public static void main(String[] args) {
        System.out.println("Hello from Java " + Runtime.version().feature() + " on Gradle.");
    }
}
