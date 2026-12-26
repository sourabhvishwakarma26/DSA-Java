package pattern_Printing.methods.Array;

public class secondLarg {
    public static void main(String[] args) {
        int arr[] = {21,12,23,12,22,17,68987,5,980,234,809};
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max)
                max=arr[i];
            }  
        int smax = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>smax && arr[i]!=max )
                smax = arr[i];
        }
        System.out.println(max);
        System.out.println(smax);
        }
    
}
