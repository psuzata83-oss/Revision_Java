
import java.util.Scanner;

//11. **Student Marks:** Accept marks in five subjects. Calculate and display:
   // - Total marks
    //- Average marks
   // - Percentage

class Mark{
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println(" enter a mark");
        int a=input.nextInt();
        int b=input.nextInt();
        int c=input.nextInt();
        int d=input.nextInt();
        int e=input.nextInt();
        int total =a+b+c+d+e;
        double Average=total/5.0;
        double Percentage=(total/100)*500;
        System.out.println("total mark : "+total);
        System.out.println("Average: "+Average);
        System.out.println("percentage: "+Percentage);


    }
}