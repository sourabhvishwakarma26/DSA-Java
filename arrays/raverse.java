package pattern_Printing.methods.Array;

public class raverse {
    public static void print(int[] arr){
        int n = arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] =  { 23,34,45,56,2,39,6,54,67};
         
        int n =arr.length;
        int i=0 ,j=n-1;
        print(arr);
         
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        print(arr);
    }
    
}
