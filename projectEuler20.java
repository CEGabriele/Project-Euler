public class projectEuler20 {
    public static void main(String[] args){
        Long num = 1L;

        for (int i=1; i<=100; i++){
            System.out.println(num);
            num *= i;
        }
        System.out.println(num);
    }
}
