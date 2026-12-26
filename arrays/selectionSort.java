package arrays;

public class selectionSort {
    public static void main(String[] args) {
        int arr [] = { 1,3,57,8,3,9,5};
        int n = arr.length;
        for(int ele : arr){
            System.out.print(ele+" " );
        }
        System.out.println();
        
        for(int i=0;i<n-1;i++){
            int max = arr[0];
            int mindex = 0;
            for(int j=i;j<n;j++){
                if(arr[j]>max){
                    max = arr[j];
                    mindex = j;

                }
            }
        
        int temp = arr[n-1];
        arr[n-1] = arr[mindex];
        arr[mindex] = temp;
    }
    for(int ele : arr){
            System.out.print(ele+" " );
        }
    System.out.println();
        
    
}
}
