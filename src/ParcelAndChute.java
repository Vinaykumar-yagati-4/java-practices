import java.util.Scanner;

public class ParcelAndChute {
    static int solve(int n, long k, long[] weight){
        if(n == 0){
            return 0;
        }
        int count = 1;
        for(int i = 1; i < n; i++){
            long difference = Math.abs(weight[i] - weight[i - 1]);
            if(difference > k){
                break;
            }
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long k = sc.nextLong();
        long[] weight = new long[n];
        for(int i = 0; i < n; i++){
            weight[i] = sc.nextLong();
        }
        System.out.println(solve(n, k, weight));
        sc.close();
    }
}
