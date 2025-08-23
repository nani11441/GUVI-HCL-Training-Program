public class issorted {
    public static void main(String[] args) {
        int arr[]={1,4,7,9,0};
        boolean check=true;
        for(int i=0; i< arr.length; i++){
            
            if(arr[i]>arr[i+1]){
                check=false;
                break;
            }
        }
        if(check){
            System.out.println("Array is sorted");

        }else{
            System.out.println("Array is not sorted");
        }
    }
    
}
