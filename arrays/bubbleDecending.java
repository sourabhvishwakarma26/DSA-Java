package arrays;

public class bubbleDecending {
    public static void main(String[] args) {
        
    
    int arr [] = { 1,6,3,56,7,8,9};
    int n  = arr.length;
     for(int i=0;i<n;i++){
            for(int j=0;j<n-1;j++){
                if(arr[j]<arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for(int ele : arr){
            System.out.print(ele+" ");

        }
        System.out.println();
    
    }

}