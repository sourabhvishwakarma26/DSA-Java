package pattern_Printing.methods.Array;

public class rollNumber {
    public static void main(String[]args){
        int marks[] = { 45,78,23,98,56,34,12};
        for(int i=0;i<marks.length;i++){
            if(marks[i]<35){
                System.out.println(i+" ");
            }
        }
    }
    
}
