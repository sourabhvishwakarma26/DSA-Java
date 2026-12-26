import java.util.Scanner;
public class area{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("ENTER LENGHT:");
        double lenght = sc.nextDouble();
        System.out.println("ENTER BREADTH:");
        double breadth = sc.nextDouble();
        double area = lenght * breadth;

        System.out.println("AREA of a rectangle:"+area);
        double parimeter = 2*(lenght + breadth);

        System.out.println("Perimeter:"+parimeter);

        if(area>parimeter){
            System.out.println("area of rectangle is greator than perimeter");
        }
    }
}