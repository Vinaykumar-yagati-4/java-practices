import java.util.Scanner;

public class PaintForTheRooms {
    static long solve(int n, long a, long b, long s, long[] litres){
        long total = 0;

        for(int i = 0; i < n; i++){
            total += litres[i];
        }

        if(b >= a * s){
            return total * a;
        }

        long q = total / s;
        long r = total % s;

        long bulkCost = q * b;
        long remainingCost = Math.min(r * a, b);

        return bulkCost + remainingCost;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long a = sc.nextLong();
        long b = sc.nextLong();
        long s = sc.nextLong();

        long[] litres = new long[n];

        for(int i = 0; i < n; i++){
            litres[i] = sc.nextLong();
        }

        System.out.println(solve(n, a, b, s, litres));

        sc.close();
    }
}