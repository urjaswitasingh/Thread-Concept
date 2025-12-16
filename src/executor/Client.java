package executor;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {
    public static void main(String[] args) {
//      Executor executor = Executors.newFixedThreadPool(10);
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        for(int i=0; i<=100; i++){
            if(i==5 || i==21){
                System.out.println("DEBUG");
            }
            ExecutorThread executorThread = new ExecutorThread(i);
            executorService.execute(executorThread);
        }
        executorService.shutdown();
    }
}
//Read about callables and write code for merge short parallelly