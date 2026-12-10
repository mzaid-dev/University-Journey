class MyThread1 extends Thread{
    public void run(){
        System.out.println("Event Numbers :");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
        System.out.println();
    }
}


class MyThread2 extends Thread{
    public void run(){
        System.out.println("Odd Numbers :");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }
        System.out.println();
    }
}

public class task2 {
    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1();
        t1.start();
        MyThread2 t2 = new MyThread2();
        t2.start();
    }
    
}
