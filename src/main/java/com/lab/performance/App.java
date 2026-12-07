package com.lab.performance;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {
        long appStart = System.nanoTime();

        List<Integer> orders = new ArrayList<>();

        // Generate 100,000 orders
        for (int i = 1; i <= 100000; i++) {
            orders.add(i);
        }

        long total = calculateTotal(orders);
        System.out.println("Total Orders: " + orders.size());
        System.out.println("Sum of Order IDs: " + total);

        // CPU task
        long start = System.nanoTime();
        performCPUTask();
        System.out.println("CPU Task Time: " + (System.nanoTime() - start) / 1_000_000.0 + " ms");

        // CPU task (optimized)
        start = System.nanoTime();
        performOptimizedCPUTask();
        System.out.println("Optimized CPU Task Time: " + (System.nanoTime() - start) / 1_000_000.0 + " ms");

        // Memory task
        System.gc();
        start = System.nanoTime();
        performMemoryTask();
        System.out.println("Memory Task Time: " + (System.nanoTime() - start) / 1_000_000.0 + " ms");

        // Memory task (optimized)
        System.gc();
        start = System.nanoTime();
        performOptimizedMemoryTask();
        System.out.println("Optimized Memory Task Time: " + (System.nanoTime() - start) / 1_000_000.0 + " ms");

        // I/O tasks
        performIOTask();
        performOptimizedIOTask();

        System.out.println("Total Application Time: " + (System.nanoTime() - appStart) / 1_000_000.0 + " ms");
    }

    public static long calculateTotal(List<Integer> orders) {
        long total = 0;
        for (Integer order : orders) {
            total += order;
        }
        return total;
    }

    // Activity 5: CPU task
    public static void performCPUTask() {
        long result = 0;
        for (int i = 0; i < 100000000; i++) {
            result += i * 2L;
        }
        System.out.println("Result: " + result);
    }

    // Activity 8: optimized CPU task (sum of i * 2 for i < n is n * (n - 1))
    public static void performOptimizedCPUTask() {
        long n = 100000000;
        long result = n * (n - 1);
        System.out.println("Optimized Result: " + result);
    }

    // Activity 6: memory task
    public static void performMemoryTask() {
        List<String> records = new ArrayList<>();
        for (int i = 0; i < 1000000; i++) {
            records.add("Customer Record " + i + " - Order Processing Information");
        }
        System.out.println("Total Records: " + records.size());
        System.out.println("Memory Used: " + usedMemoryMB() + " MB");
    }

    public static void performOptimizedMemoryTask() {
        int totalRecords = 1000000;
        for (int i = 0; i < totalRecords; i++) {
            String record = "Customer Record " + i;
            // Process the record without retaining it
        }
        System.out.println("Processed Records: " + totalRecords);
        System.out.println("Optimized Memory Used: " + usedMemoryMB() + " MB");
    }

    // used heap in MB
    public static long usedMemoryMB() {
        Runtime rt = Runtime.getRuntime();
        return (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
    }

    // Activity 7: I/O task
    public static void performIOTask() {
        long startTime = System.nanoTime();
        try {
            FileWriter writer = new FileWriter("orders.txt");
            for (int i = 1; i <= 10000; i++) {
                writer.write("Order ID: " + i + "\n");
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        long endTime = System.nanoTime();
        System.out.println("I/O Execution Time: " + (endTime - startTime) / 1_000_000.0 + " ms");
    }

    public static void performOptimizedIOTask() {
        long startTime = System.nanoTime();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("orders_optimized.txt"))) {
            for (int i = 1; i <= 10000; i++) {
                writer.write("Order ID: " + i);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        long endTime = System.nanoTime();
        System.out.println("Optimized I/O Execution Time: " + (endTime - startTime) / 1_000_000.0 + " ms");
    }
}
