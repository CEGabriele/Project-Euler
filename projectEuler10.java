public class projectEuler10 {
    public static void main(String[] args){
        long sum = 0L;
        for (int num = 2; num<2000000; num++){
            if (isPrime(num) == true){
                sum += num;
            }
        } 
        System.out.println(sum);
    }
    public static boolean isPrime(int num){
        for (int i = 2; i<num; i++){
            if (num % i == 0){
                return false;
            }
        } return true;
    }
}

