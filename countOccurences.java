import java.util.Scanner;

public class countOccurences {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the element of the array");
        int size=sc.nextInt();
        for(int i=0;i<size;i++){

        }
        int arr[]={1,2,3,4,1,3,4};
        int x=4;
        int count =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                count++;
            }
        }
        System.out.println("count of x in the array:"+count);
    }
    
}
