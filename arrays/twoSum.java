package arrays;
public class twoSum{
    public static void main(String[]args){
        int arr[] = { 32,43,54,12,45,56};
        int n = arr.length;
        int ans[] = new int[2];
        int x = 55;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j] == x){
                    ans[0]=i; ans[1]=j;
                    break;
                }

            }
            
        }
        System.out.println(ans[]);
         
    }
}