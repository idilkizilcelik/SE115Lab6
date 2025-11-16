import java.util.Random;
public class scenario3 {
    public static void main(String [] args){
        Random a= new Random();
        String [] weatherprob = new String [100];
        for(int i=0 ; i<40; i++) {
            weatherprob[i] = "Sunny";
        }
        for(int i= 40; i<70; i++){
            weatherprob[i]= "Cloudy";
        }
        for(int i= 70; i<90; i++){
            weatherprob[i]= "Rainy";
        }
        for(int i=90; i<100; i++){
            weatherprob[i]= "Stormy";
        }
        //sayaçlar:
        int stormycounter=0;
        int sunnycounter=0;
        int cloudycounter=0;
        int rainycounter=0;

        for(int day= 0; day<1_000_000; day++){
            int b= a.nextInt(100);
            String weather = weatherprob[b];
            if(weather.equals("Sunny")){
                sunnycounter++;
            }else if (weather.equals("Stormy")){
                stormycounter++;
            }else if(weather.equals("Cloudy")){
                cloudycounter++;
            }else{
                rainycounter++;
            }
        }

        System.out.println();

        printresult("Sunny", sunnycounter);
        printresult("Cloudy", cloudycounter);
        printresult("Stormy", stormycounter);
        printresult("Rainy", rainycounter);


    }
    public static void printresult(String type , int count){
        double percent = (count / 1_000_000.0) *100;
        System.out.printf("%-7s : %8d (%.2f%%)%n" , type, count,percent);
    }


}
