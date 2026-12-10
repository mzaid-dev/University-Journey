class Thread2 extends Thread {
    public void run(){
        for (int i = 1; i <= 5; i++) {
            System.out.println("M Zaid");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }

}

public class task4 {
    public static void main(String[] args) {
        
        
        Thread2 t2 = new Thread2();

        t2.start();
    }
}

