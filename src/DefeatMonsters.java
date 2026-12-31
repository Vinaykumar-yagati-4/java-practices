import java.util.Arrays;
import java.util.Scanner;

public class DefeatMonsters {
    static class Monster{
        long power;
        long bonus;

       Monster(long power, long bonus){
            this.power = power;
            this.bonus = bonus;
        }
    }
    static int solve(int n, long energy, Monster[] monsters){
        Arrays.sort(monsters,(a,b) -> Long.compare(a.power, b.power));
        int count = 0;

        for(int i = 0; i < n; i++){
            if(energy >= monsters[i].power){
                energy += monsters[i].bonus;
                count++;
            }else{
                break;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long energy = sc.nextLong();

        long[] power = new long[n];
        long[] bonus = new long[n];

        for(int i = 0; i < n; i++){
            power[i] = sc.nextLong();
        }
        for(int i = 0; i < n; i++){
            bonus[i] = sc.nextLong();
        }

        Monster[] monsters = new Monster[n];
        for(int i = 0; i < n; i++){
            monsters[i] = new Monster(power[i], bonus[i]);
        }

        System.out.println(solve(n, energy, monsters));

        sc.close();
    }
}
