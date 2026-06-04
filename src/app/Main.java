package app;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        int[] numbers = new DataRepository().getData();
        DataHandler dataHandler = new DataHandler();

        System.out.println("Initial values: " + Arrays.toString(numbers));

        Thread thread1 = new Thread(() -> dataHandler.modify(numbers));
        Thread thread2 = new Thread(() -> dataHandler.modify(numbers));

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("New values: " + Arrays.toString(numbers));
    }
}

