public class arrSum {
    public static void main(String[] args){
        int[] arr= {10,20,30};
        int sum = 0;

        for(int i = 0; i< arr.length; i++){
            sum += arr[i];
        }
        System.out.println("The sum of total element in the array is: "+sum);
    }
}
