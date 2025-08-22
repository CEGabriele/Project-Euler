public class projectEuler6 {
    public static void main(String[] args){
        int sum = 0;
        int squareSum = 0;
        for (int i = 1; i<=100; i++){
            sum+=Math.pow(i, 2);
            squareSum+=i;
        }
        squareSum = (int)Math.pow(squareSum, 2);
        System.out.println(sum);
        System.out.println(squareSum);
        System.out.println(squareSum-sum);
    }
}
