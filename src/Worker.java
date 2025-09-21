public class Worker implements Runnable{

    String name;

    public Worker(String name) {
        this.name = name;
    }

    @Override
    public void run() {

        for (int i=0; i< 3; i++){

            System.out.println("Isci " + name + ", ref "+ i +" -i duzur...");


            try {
                int sleepTime = 1000+ (int) (Math.random()* 2000);
                Thread.sleep(sleepTime);

            } catch (Exception e) {
                e.printStackTrace();
            }


        }

    }
}
