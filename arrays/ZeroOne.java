package  arrays;

public class ZeroOne {
    public static void main(String[] args) {
    int arr[] = { 0,0,1,0,1,0,1};
    int n = arr.length;
    int zeroCount=0;
    int oneCount=0;
    for(int i=0;i<n;i++){
        if(arr[i]==0){
            zeroCount++;
        }
        else{
            oneCount++;
        }
    }
    for(int i=0;i<zeroCount;i++){
         System.out.print(arr[i] = 0);
    }
    for(int j=zeroCount;j<n;j++){
         System.out.print(arr[j] = 1);
    }
    
    
}
}