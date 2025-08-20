import java.util.Scanner;

public class Conditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your score");
        // int score =sc.nextInt();
        float score =sc.nextFloat();
        if (score>=90){
            System.out.println("Grade A");
        }else if(score >= 80){
            System.out.println("Grade B");
        }else if (score>=70) {
            System.out.println("Grede C");
        }else if(score >=40){
            System.out.println("Grage.D");
        }
        else{
            System.out.println("if it is fail");
        }
        }
    
}
