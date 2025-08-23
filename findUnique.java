
public class findUnique {
    public static void main(String[] args) {
        int u[]={1,2,3,4,2,1,3};
        for(int s=0;s<u.length;s++){
            for(int j=s+1;j<u.length;j++){
                if(u[s]==u[j]){
                    u[s]=-1;
                    u[j]=-1;
                }

            }

        }for(int s=0;s<u.length;s++){
        if(u[s]>=0){
           System.out.println(u[s]);
        }
    }}
}
