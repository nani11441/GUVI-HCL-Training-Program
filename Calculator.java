import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter first Number: ");
        int a=sc.nextInt();
        System.out.println("Enter second number: ");
        int b=sc.nextInt();

        System.out.println("Choose the operation:");
        System.out.println("1.Addition");
        System.out.println("2.Substraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        System.out.println("5.Modulo");

        int choice=sc.nextInt();

        switch(choice){
                case 1: System.out.println(a+b);
                break;
                case 2: System.out.println(a-b);
                break;
                case 3: System.out.println(a*b);
                break;
                case 4: System.out.println(a/b);
                break;
                case 5: System.out.println(a%b);
                break;
                default: System.out.println("Invali choice of operation");
                break;
        }
    }
}
