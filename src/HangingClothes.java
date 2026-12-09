import java.util.Arrays;
import java.util.Scanner;

public class HangingClothes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long L = sc.nextLong();

        long[] arr = new long[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextLong();
        }

        Arrays.sort(arr);

        long total = 1;
        int count = 0;

        for(int i = 0; i < n; i++){
            total += arr[i] + 1;

            if(total <= L){
                count++;
            }else{
                break;
            }
        }

        System.out.println(count);

        sc.close();
    }
}
