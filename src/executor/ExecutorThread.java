package executor;

public class ExecutorThread implements Runnable{
    int num =0;
    public ExecutorThread(int num){
        this.num = num;
    }
    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName() + "  " + num);
    }
}
