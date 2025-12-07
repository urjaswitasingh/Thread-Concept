package createthreadwithrunnable;

public class RunnableThread implements Runnable{

    @Override
    public void run(){
        System.out.println("I am currently running on thread:" +Thread.currentThread().getName());
    }
}
