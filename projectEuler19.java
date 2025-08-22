public class projectEuler19 {
    public static void main(String[] args){
        int day = 2;
        int sundayCount = 0;
        for (int year = 1900; year <= 2000; year++){
            for (int month = 1; month<=12; month++){
                if (day % 7 == 1){
                    sundayCount+=1;
                }
                if (month == 4 || month == 6 || month == 9 || month == 11){
                    day += 30;
                } else if (month == 2){
                    if (year % 100 != 0 && year %4 == 0){
                        day += 29;
                    } else if (year % 400 ==0){
                        day+=29;
                    }
                    else{
                        day += 28;
                    }
                } else{
                    day += 31;
                }
                day = day % 7;

            }
            
        }
        System.out.println(sundayCount);
    }
}

