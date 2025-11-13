public class Demo {

    public static void main(String[] args){
        MyThread t1 = new MyThread("thread-1");
        t1.start();

        MyRunnable task2 = new MyRunnable("task-2");
        Thread t2 = new Thread(task2);
        t2.start();

        // method 3 : anonymous Runnable
        Thread t3 = new Thread(new Runnable(){
            @Override
            public void run(){
                for(int i = 1;i<=3;i++){
                    System.out.println("anonymous task: " + i);
                    try{
                        Thread.sleep(500);
                    }catch(InterruptedException e){
                        System.out.println("anonymous task interrupted");
                    }
                }
            }
        });
        t3.start();

        //method 4: lambda expression
        Thread t4 = new Thread(()->{
            for(int i = 1;i<=3;i++){
                System.out.println("lambda task: " + i);
                try{
                    Thread.sleep(500);
                }catch(InterruptedException e){
                    System.out.println("lambda task interrupted");
                }
            }
        });
        t4.start();

        System.out.println("main thread finished creating all threads");
    }





}
