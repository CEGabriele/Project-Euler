import java.util.ArrayList;

public class ProjectEuler3 {
    public static void main(String[] args){
        ArrayList<Double> factors = new ArrayList<Double>();
        for (double i=2; i<Math.sqrt(600851475143.0); i++){
            if (600851475143.0 % i == 0.0){
                factors.add(i);
                factors.add(600851475143.0/i);
                
            }
        }
        System.out.println(factors);
        ArrayList<Double> primeNums = new ArrayList<Double>();
        
        for (double i=0; i<factors.size();i++){
            System.out.println(i);
            for (double j=2.0; j<Math.sqrt(factors.get((int)i));j++){
                if (factors.get((int)i) % j == 0.0){
                    break;
                }
                if (j+1>=Math.sqrt(factors.get((int)i))){
                    primeNums.add(factors.get((int)i));
                }
            }
            
        }
        System.out.println(primeNums);
    }
}
