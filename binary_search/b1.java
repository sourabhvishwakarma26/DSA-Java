package loops.binery_search;

public class b1 {
    public static void main(String[] args) {
        int arr[] = {5, 10, 15, 20, 25, 30, 35};
        int target = 10;
        int low = 0;
        int high = arr.length-1;
        while(low<=high){
            int mid = (low + high )/2;
            if(arr[mid]==target){
                System.out.println("Found it index :"+mid);
                break;
            }
        
            else if(arr[mid]<target){
                low = mid + 1;
            }
            else{
                high = mid-1;
            }
            
        }
    }
    }
    

