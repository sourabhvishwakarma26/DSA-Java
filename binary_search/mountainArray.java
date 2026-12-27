package binary_search;

public class mountainArray {
    public static void main(String[] args) {
        int [] arr = { 1,4,6,8,4,3,2};
        int n = arr.length;
        int low = 1,high = n-2;
        while(low<=high){
            int mid = (low + high) / 2;
            if(arr[mid]>arr[mid - 1] && arr[mid]>arr[mid + 1]){
                 System.out.println("Peak value at index no.: "+mid);
                 break;
            }
            else if (arr[mid]>arr[mid - 1] && arr[mid]<arr[mid + 1]){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
         
         
        }
    }
    

