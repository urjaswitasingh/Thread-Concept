package multiplethreads;

public class Client {
    public static void main(String [] args){
        for(int i=0; i<= 100; i++){
            MultipleThreads multipleThreads = new MultipleThreads(i);
            Thread thread = new Thread(multipleThreads);
            thread.start();
        }
    }
}
