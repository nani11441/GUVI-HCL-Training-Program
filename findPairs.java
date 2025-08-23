public class findPairs {
    public static void main(String[] args) {
        int arr[]={2,3,4,1,4,2,4};
        int target=7;
         int ans=0;
        for(int i=0; i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(arr[i]+" ,"+arr[j]);
                    ans++;
                }
            }

        }
         System.out.println("the pair of count is:" +ans);
    }
    
}
