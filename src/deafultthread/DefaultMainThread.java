package deafultthread;

public class DefaultMainThread {
    public static void main(String [] args){
        System.out.println(Thread.currentThread().getName());
        hello();

    }

    public static void hello(){
        System.out.println(Thread.currentThread().getName());
        System.out.println("hello");
    }
}
