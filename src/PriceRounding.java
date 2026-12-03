import java.util.Scanner;

public class PriceRounding {
    static long round5(long x){
        long remainder = x % 5;

        if(remainder <= 2){
            return x - remainder;
        }else{
            return x + (5 - remainder);
        }
    }

    static long solve(int n, long[] prices){
        long total = 0;
        long separateTotal = 0;
        for(int i = 0; i < n; i++){
            total += prices[i];
            separateTotal += round5(prices[i]);
        }
        long togetherTotal = round5(total);
        return togetherTotal - separateTotal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc. nextInt();
        long[] prices = new long[n];

        for(int i = 0; i < n; i++){
            prices[i] = sc.nextLong();
        }
        System.out.println(solve(n, prices));

        sc.close();
    }
}
