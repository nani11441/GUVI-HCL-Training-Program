import java.util.Scanner;

public class arrayRevers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of an array");
        int n=sc.nextInt();
        System.out.println("Enter the array elements");
        int[] arr=new int[n];
        // Arrays.sort(arr);
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int i=0;
        int j=n-1;
        while (i<j) 
        {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        
        for(i=0;i<n;i++){
            System.out.print(arr[i]+"  ");
        }
        
    }
    
}
