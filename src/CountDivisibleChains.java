import java.util.Scanner;

public class CountDivisibleChains {
    static final int MOD = 10000;
    static int solve(int n, int k){
        if(k == 1){
            return n * MOD;
        }
        long minValue = 1;
        for(int i = 1; i < k; i++){
            minValue *= 2;

            if(minValue > n){
                return 0;
            }
        }

        int[] dp = new int[n + 1];
        for(int v = 1; v <= n; v++){
            dp[v] = 1;
        }
        for(int len = 2; len <= k; len++){
            int[] nextDp = new int[n + 1];
            for(int v = 1; v <= n; v++){
                if(dp[v] == 0){
                    continue;
                }
                for(int next = 2 * v; next <= n; next += v){
                    nextDp[next] = (nextDp[next] + dp[v]) % MOD;
                }
            }
            dp = nextDp;
        }
        int answer = 0;
        for(int v = 1; v <= n; v++){
            answer = (answer + dp[v]) % MOD;
        }
        return answer;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        System.out.println(solve(n, k));
        sc.close();
    }
}
