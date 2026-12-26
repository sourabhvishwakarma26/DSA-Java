package arrays;
public class arraySorted{
    public static void main(String[] args) {
        
    
    int [] arr = { 1,5,3,7};
    int n=arr.length;
    boolean sorted = true;
    for(int i=0;i<n-1;i++){
         
            if(arr[i]>arr[i+1]){
                 sorted = false;
                 break;
            }
             
            
        }
        if(sorted == true){
            System.out.println("TRUE");
        }
        else{
            System.out.println("FALSE");
        }
    }

}
