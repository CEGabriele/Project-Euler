public class projectEuler12 {
    public static void main(String[] args){
        int num = 1;
        long sum = 0L;
        while (true){
            sum += num;
            int factors = 0;
            for (long i=1L; i<=sum; i++){
                if (sum % i == 0){
                    factors += 1;
                    if (factors > 500){
                        System.out.print(sum);
                        break;
                    }
                }
            }
            num+=1;
        }
    }
}
