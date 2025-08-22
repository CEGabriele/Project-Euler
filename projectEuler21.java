import java.util.ArrayList;
public class projectEuler21 {
    public static void main(String[] args){
        ArrayList<Integer> nums = new ArrayList<Integer>();
        for(int i=200; i<=300; i++){
            if (!nums.contains(i)){
                int sum = 0;
                for (int j=1; j<=i; j++){
                    if (i % j == 0){
                        sum += j;
                    }
                }

                System.out.println(i);
                System.out.println(sum);
                int secondSum = 0;
                if (sum != i){
                    for (int k=1; k<=sum; k++){
                        if (sum % k == 0){
                            secondSum += k;
                        }
                    } 
                    System.out.println(secondSum);
                }

                if (i == secondSum){
                    nums.add(i);
                    nums.add(sum);
                }
                
            }
        }
        System.out.println(nums);
    }
}

