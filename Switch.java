import java.util.Scanner;

public class Switch {
    public static void main(String []arg){
          System.out.println("enter your day");
          Scanner sc=new Scanner(System.in);
          int day=sc.nextInt();
          switch (day) {
            case 1:
            System.out.println("sunday");
                
                break;
            case 2:
            System.out.println("Monday");
                break;
            case 3:
            System.out.println("Tuesday");
            break;
            case 4:
            System.out.println("wenesday");
            break;
            case 5:
            System.out.println("Thursday");
            break;
            case 6:
            System.out.println("frieday");
            break;
            case 7:
            System.out.println("saturday");
            break;
          
            default:
            System.out.println("It is invalid");
                break;
          }
        }


    
}
