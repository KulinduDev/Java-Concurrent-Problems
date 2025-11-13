public class Demo {

    public static void main(String[] args){
        MyThread t1 = new MyThread("thread-1");
        t1.start();

        MyRunnable task2 = new MyRunnable("task-2");
        Thread t2 = new Thread(task2);
        t2.start();
    }

    // method 3 anonymous runnable


}
