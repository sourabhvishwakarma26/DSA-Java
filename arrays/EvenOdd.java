package pattern_Printing.methods.Array;

public class EvenOdd {
    public static void main(String[] args) {
        int arr[] = { 23,12,4,5,7,3,4,8,9,10,14};
        int n = arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                System.out.println(arr[i]+"   Even numbers");
            }
            else{
                System.out.println(arr[i]+"  Odd numbers");
            }
        }
    }
    
}
