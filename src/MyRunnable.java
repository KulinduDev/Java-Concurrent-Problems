public class MyRunnable implements Runnable {

    private String taskName;

    public MyRunnable(String taskName){
        this.taskName = taskName;
    }

    @Override
    public void run(){
        for(int i = 1;i<=3;i++){
            System.out.println(taskName + ": " + i);
            try{
                Thread.sleep(500);
            }catch(InterruptedException e){
                System.out.println(taskName + " interrupted");
            }
        }
    }
}
