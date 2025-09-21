public class RunnersMain {
    public static void main(String[] args) throws InterruptedException {

        Runners runner1 = new Runners(1000);
        Runners runner2 = new Runners(3000);

        Thread thread1 = new Thread(runner1, "Lando Norris");
        Thread thread2 = new Thread(runner2, "Charles Leclerc");

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Qalib : " + Runners.getWinner());
    }
}
