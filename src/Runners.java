public class Runners implements Runnable{
    int time;
    static String winner;

    public Runners(int time) {
        this.time = time;
    }



    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()+" yarisa basladi !");
        try { Thread.sleep(time); } catch (InterruptedException e) {}
        System.out.println(Thread.currentThread().getName()+" yarisi bitirdi !");

        if (winner==null){
            winner= Thread.currentThread().getName();
        }

    }

    public static String getWinner() {
        return winner;
    }
}
