package pattern_Printing.methods.Array;

public class GreatorNum {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,5,6,7};
        int x = 0,count = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>x){
                count++;
            }
             
        }
        System.out.println(count);
    }
    
}
