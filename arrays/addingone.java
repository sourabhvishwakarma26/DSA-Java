package  arrays;

public class addingone {
    public static void main(String[] args) {
        int [] arr = { 2,5,4,8};
        int n = arr.length;
        for(int i=0;i<n;i++){
            if(arr[n-1] != 9){
                arr[n-1] +=1;
                break;
            }
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
    
}
