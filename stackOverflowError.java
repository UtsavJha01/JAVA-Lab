public class stackOverflowError {
    public static void recursiveMethod(){
        recursiveMethod();
    }

    static void main(String[] args) {
        try{
            recursiveMethod();
        }
        catch (StackOverflowError e){
            System.out.println("Error Caught: Call stack memory is full (Stack Overflow Error).");
        }
    }
}
