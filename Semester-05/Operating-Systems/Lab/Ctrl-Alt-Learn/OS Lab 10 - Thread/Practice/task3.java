class Thread1 implements Runnable {
    public void run(){
        for (int i = 1; i <= 5; i++) {
            System.out.println("M Zaid");
        }
    }

}

public class task3 {
    public static void main(String[] args) {
        Thread1 t1 = new Thread1();
        
        Thread thread = new Thread(t1);

        thread.start();
    }
}

