import java.util.Arrays;

public class fibseries {
    public static int fibNum(int n, int f[]){

        if(n==0 || n==1){
            return n;
        }
        if(f[n] != -1){
            return f[n];
        }

        f[n]=fibNum(n-1, f)+fibNum(n-2, f);
        return f[n];
    }

    public static int fibTabulation(int n){
        int dp[]= new int[n+1];
        dp[0]=0;
        dp[1]=1;

        for(int i=2; i<=n; i++){
            dp[i]= dp[i-1]+dp[i-2];
        }
        return dp[n];
    }

    public static void main(String[] args){
        int n=5;
        int f[]= new int[n+1];
        Arrays.fill(f, -1);
        System.out.println(fibTabulation(n));
    }
}
