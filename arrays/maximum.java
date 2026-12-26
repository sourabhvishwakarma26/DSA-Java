package Array;
import java.util.Scanner;
public class maximum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = { 3,4,5,5,6,7,8,12,34,5,7,2,43,78};
        int max = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<max)
            
            max = arr[i];
        }
        System.out.println(max);
    }
    
}
