import java.util.Scanner;

public class array1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        int number [] = new int[size];
        // taking element from user
        System.out.println("Enter the element of the array:");
        for(int i=0; i< size; i++){
            number[i]=sc.nextInt();
        }
        // printing the elements
        for(int i=0; i<size; i++){
            System.out.println(number[i]+ "   ");
        }
    }
}
