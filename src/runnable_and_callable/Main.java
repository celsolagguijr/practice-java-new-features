package runnable_and_callable;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    
    public static void main(String[] args){
        
        // Runnable Task : Cant return a value
        // Old implementation
        Thread thread = new Thread( new TaskRunnable());
        thread.start();
        
        // new implementation using lamda function
        runTask(() -> {
            System.out.println("Hello world from lambda function");
        });           
        
        // Callable : Can return a value
        // a lamda that returns value.
        String callableValue = callableTask(() -> {
            Thread.sleep(1000);
            return "Hello world from callable future";
        });
        System.out.println(callableValue);

    }

    public static void runTask(Runnable task) {
        Thread thread = new Thread(task);
        thread.start(); 
        try {
            thread.join();        
        } catch (Exception e) {
            e.printStackTrace();    
            Thread.currentThread().interrupt();
        }
    }

    // using generic type for reusability
    public static <T> T callableTask(Callable<T> callable){
         ExecutorService executor = Executors.newSingleThreadExecutor();
         try {
             Future<T> future = executor.submit(callable);
            
            // future.cancel(false);
            // future.isCancelled();
            // future.isDone();

            return future.get();
         } catch (Exception e) {
            e.printStackTrace();
            return null;
         }finally{
            executor.shutdown();
         }
         
    }
}