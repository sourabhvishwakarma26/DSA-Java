package pattern_Printing.methods.Array;

public class maxNum {
    public static void main(String[] args) {
        int arr[] = {21,12,23,12,22,17};
        int max = -1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max)
                max=arr[i];
        
         } 
         System.out.println(max);
            
        }
    }
    

