package multiplethreads;

public class MultipleThreads implements  Runnable{
    int num =0;
    public MultipleThreads(int num){
        this.num = num;
    }

    @Override
    public void run(){
        System.out.println("Number " + num+ " currently running on thread" + Thread.currentThread().getName());
    }
}
