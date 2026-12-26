package pattern_Printing.methods.Array;

public class secondminimum {
    public static void main(String[] args) {
        int arr[] = { 1,2,3,4,5};
        int n = arr.length;
        int min = Integer.MAX_VALUE;
         
        for(int i=0;i<n;i++){
            if(arr[i]<min){
                min = arr[i];
            }
        }
        System.out.println(min);
        int smin = Integer.MAX_VALUE;
        for(int i=0;i<smin;i++){
            if(arr[i]<smin && arr[i] != min){
                smin = arr[i];
            }
        }
        System.out.println(smin);
        int arrayList [] = new int[n];
        if(smin == Integer.MAX_VALUE) {
       ans.add(-1);
        return ans;
}

    }
    
}
