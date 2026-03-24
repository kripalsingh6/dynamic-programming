import java.util.Arrays;

public class climbingStairs {

    //recursion method
    
    public static int countWays(int n){

        if(n==0){
            return 1;
        }
        if(n<0){
            return 0;
        }
        return countWays(n-1)+ countWays(n-2);
    }

    //recursion + memorization
    public static int DPWays(int n,int ways[]){

        if(n==0){
            return 1;
        }
        if(n<0){
            return 0;
        }
        if(ways[n] != -1){
            return ways[n];
        }
        return DPWays(n-1,ways)+ DPWays(n-2,ways);
    }

    // tabulation method

    public static int dpTab(int n){
        int ways[]= new int[n+1];
        ways[0]=1;
        for(int i=1; i<=n; i++){
            if(i==1){
                ways[i]= ways[i-1];
            }else{
                ways[i]= ways[i-1]+ways[i-2];
            }
            
        }
        return ways[n];
    }

    public static void main(String[] args) {
        int n=5;
        // int ways[]= new int[n+1];
        // Arrays.fill(ways, -1);
        // System.out.println(DPWays(n, ways));
        System.out.println(dpTab(n));

    }
}
