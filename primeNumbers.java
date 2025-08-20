public class primeNumbers {
    public static void main(String[] args) {
        for(int number = 1; number<=100;number++){
            boolean isPrime = true;
            if(number<=1){
                isPrime = false;

            }else{
                for(int divisor =2; divisor<= number/2;divisor++){
                    if(number%divisor==0){
                        isPrime = false;
                        break;
                    }
                }
            }
            if(isPrime){
                System.out.print(number+ " ");
            }
        }
    }
    
}
