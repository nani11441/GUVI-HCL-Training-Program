import java.util.*;
public class Loops {
    public static void main(String []args){

        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int count=1;

        for(int i=1;i<=n;i++){
            for(int j=n-i+1;j>=1;j--){
                System.out.print("  ");
            }
            for(int k=1;k<=count;k++){
                System.out.print(" * ");
            }
            count+=2;
            System.out.println();
        }
    }
    
}
