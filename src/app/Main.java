package app;

public class Main {

    public static void main(String[] args) {
        int[] numbers = new DataRepository().getData();
        DataHandler dataHandler = new DataHandler();

        Runnable task = () -> {
            for (int num : numbers) {
                System.out.println("Initial value is " + num);
                int newNum = dataHandler.modify(num);
                System.out.println("New value is " + newNum);
            }
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);

        thread1.start();
        thread2.start();
    }
}

