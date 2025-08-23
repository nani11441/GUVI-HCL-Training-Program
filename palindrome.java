public class palindrome {
    public static boolean ispalindrome(String str) {
        int left=0;
        int right=str.length()-1;
        while (left<right) {
            if (str.charAt(left)!=str.charAt(right)){
                return false;

            } 
             left++;
            right--;
        }
            
            return true;   
    }
    public static void main(String[] args) {
        String str="nitin";
        if(ispalindrome(str)){
            System.out.println("yeas it is a palindrome");
        }
        else{
            System.out.println("it is not palindrome");
        }
    }
}
