class myTask implements Runnable{
    public void run(){
        for(int i = 1; i<=5;i++){
            System.out.println("Runnable Thread: "+i);
        }
    }
}

public class RunnableInterface {
    static void main(String[] args) {
        myTask task = new myTask();
        Thread t1 = new Thread(task);
        t1.start();
    }
}
