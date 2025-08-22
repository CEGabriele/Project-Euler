public class ProjectEuler5 {
    public static void main(String[] args){
        int x = 2520;
        while(true){
            boolean flag=true;
            for (int i=1; i<=20; i++){
                if (x%i!=0){
                    flag = false;
                    break;
                }
            }
            if (flag == true){
                System.out.println(x);
                break;
            }
            x++;

        }
    }
}
