package createthreadwithrunnable;

public class Client {
    public static void main(String[] args){
        System.out.println("working on thread:" +Thread.currentThread().getName());
        RunnableThread runnableThread = new RunnableThread();
        Thread thread = new Thread(runnableThread);
        thread.start();
        System.out.println("Currently running on thread:" + Thread.currentThread().getName());
    }
}
