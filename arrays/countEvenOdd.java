package pattern_Printing.methods.Array;

public class countEvenOdd {
    public static void main(String[] args) {
        int arr[] = { 23,12,4,5,7,3,4,8,9,10,14};
        int n = arr.length;
        int even_count=0;
        int odd_count=0;
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                 even_count++;
            }
            else{
                 odd_count++;
            }
        }
        System.out.println("Even count: "+even_count);
        System.out.println("Odd count: "+odd_count);
    }
    
}
