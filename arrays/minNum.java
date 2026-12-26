package pattern_Printing.methods.Array;

public class minNum {
    public static void main(String[] args) {
        int arr[] = {21,12,23,12,22,17};
        int min = 100;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min)
                min=arr[i];
        
         } System.out.println(min);
            
        }

    
}
