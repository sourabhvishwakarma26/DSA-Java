package Array;

public class searchElement {
    public static void main(String[] args){
        int marks[] = {34,45,56,65,78,32};
        int search=56;
        boolean found = false;
        for(int i=0;i<marks.length;i++){
            if(marks[i]==search){
                found = true;
                System.out.println("Found it");
            }
             
        }
        if(found = false){
            System.out.println("Not found");
        }
    }
    
}
