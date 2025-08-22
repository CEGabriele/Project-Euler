import java.util.ArrayList;
public class ProjectEuler7 {
    
    public static void main(String[] args){
        ArrayList<Integer> primes = new ArrayList<Integer>();
        boolean prime = true;
        int x = 2;
        while (primes.size()<10001){
            prime = true;
            for (int i = 2; i<=Math.sqrt(x); i++){
                if (x%i == 0){
                    prime = false;
                    break;
                }
            }
            if (prime){
                primes.add(x);
                System.out.println(primes);
            }
            x++;
        }
    }
    
}
