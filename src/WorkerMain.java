public class WorkerMain {
    public static void main(String[] args) {

        Worker w1 = new Worker("Leyla");
        Worker w2 = new Worker("Kamal");

        Thread t1 = new Thread(w1);
        Thread t2 = new Thread(w2);

        t1.start();
        t2.start();


        while (t1.isAlive() || t2.isAlive()){

            System.out.println( "Leylanin veziyyeti : " + t1.getState());
            System.out.println("Kamalin veziyyeti : " + t2.getState());

            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                e.getMessage();
            }

        }
        System.out.println("Butun refler duzedildi ! ");




    }
}
