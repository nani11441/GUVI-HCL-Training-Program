import java.util.Scanner;

public class age {

   

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter your age");
      int age=sc.nextInt();
      if(age<0){
        System.out.println("wrong input");
      }else if (age>0 && age<=12) {
        System.out.println("It is daclare child");
        
      }else if (age>12 && age<=18){
        System.out.println("it is declare boy");

      }else if(age>18&& age<=30){
        System.out.println("it is declare adult");
      }else if(age>30&&age<=40){
        System.out.println("it is declare man");
      }else{
        System.out.println("it is declare as invalid");
      }
   }}