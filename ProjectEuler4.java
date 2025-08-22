public class ProjectEuler4 {
    public static void main(String[] args){
        int answer = 0;
        for (int i=100; i<1000; i++){
            for (int j=100; j<1000; j++){
                String temp = Integer.toString(j*i);
                if (temp.length() == 5){
                    if (temp.substring(0,1).equals(temp.substring(4)) && temp.substring(1,2).equals(temp.substring(3,4))){
                        if (Integer.valueOf(temp)>answer){
                            answer = Integer.valueOf(temp);
                        }
                    }
                } else{
                    if (temp.substring(0,1).equals(temp.substring(5)) && temp.substring(1,2).equals(temp.substring(4,5)) && temp.substring(2,3).equals(temp.substring(3,4))){
                        if (Integer.valueOf(temp)>answer){
                            answer = Integer.valueOf(temp);
                        }
                    }
                }
            }
            System.out.println(answer);
        }
    }
    
}
