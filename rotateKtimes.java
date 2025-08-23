import java.util.Arrays;
import java.util.Scanner;

public class rotateKtimes {
    public static int[] rotateKtimes(int numbers[],int k,int n) {
        k=k%n;
        int ans []=new int[n];
        int j=0;
        for(int i=n-k;i<n;i++){
            ans[j++]=numbers[i];
        }
        for(int i=0; i<n-k; i++){
            ans[j++ ]=numbers[i];
        }
        return ans;
    }
        public static void main(String[] args) {
            
         
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of an array:");
        int n = sc.nextInt();
        int numbers[]=new int[n];
        System.out.println("Enter the element of the array");
        for(int i=0; i<n; i++){
            numbers[i] =sc.nextInt();

        }
        System.out.println("Enter k:");
        int k=sc.nextInt();
        System.out.println( Arrays.toString(rotateKtimes(numbers, k, n)));
        
    }
    
}
