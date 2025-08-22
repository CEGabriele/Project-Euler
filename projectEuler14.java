public class projectEuler14 {
    public static void main(String[] args){
        long longestChain = 0L;
        long startingNum =  0L;
        for (long i=1L; i<1000000L; i++){
            long currentNum = i;
            long terms = 1;
            while (currentNum != 1){
                if (currentNum% 2 == 0){
                    currentNum = currentNum / 2;
                } else{
                    currentNum = currentNum * 3 + 1;
                } terms+=1;
            }
            if (terms > longestChain){
                longestChain = terms;
                startingNum = i;
            }
        }
        System.out.println(startingNum);
    }
}
