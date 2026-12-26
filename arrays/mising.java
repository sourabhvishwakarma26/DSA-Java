package pattern_Printing.methods.Array;

public class mising {
    public static void main(String[] args) {
        int arr[] = { 1,4,3,2,6};
        long n = arr.length + 1;
        long sum = n*(n+1)/2;
        int arrSum = 0;
        for(int ele : arr){
             arrSum += ele;
        }
        System.out.println( sum - arrSum);


    }
}
