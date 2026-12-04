public class ArrayIndexBound {
    static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        try{
            System.out.println(arr[5]);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array Index!");
        }
        System.out.println("Program Continues...");
    }
}
