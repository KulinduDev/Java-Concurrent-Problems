public class MyThread extends Thread{

    private String threadName;

    public MyThread(String threadName){
        this.threadName = threadName;
    }

    @Override
    public void run(){
        for(int i =1;i<=3;i++){
            System.out.println(threadName + ": " + i);
            try{
                Thread.sleep(500);
            }catch(InterruptedException e){
                System.out.println(threadName + " interrupted.");
            }
        }
    }

}
