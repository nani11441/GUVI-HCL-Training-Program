public class arrayswapproblems {
    public static void swap(int a,int b) {
        System.out.println("enter the before swaping");
        System.out.println("a"+a);
        System.out.println("b"+b);
        //   a=a+b;
        //   b=a-b;
        //   a=a-b;
        int temp=a;
        a=b;
        b=temp;
        System.out.println("enter the after swaping");
        System.out.println("a"+a);
        System.out.println("b"+b);
        
    }
    public static void main(String[] args) {
        int a=10;
        int b=12;
        swap(a,b);
        
    }
    
}
