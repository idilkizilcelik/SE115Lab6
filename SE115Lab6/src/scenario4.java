import java.util.Random;
public class scenario4 {
    public static void main(String [] args){
        Random a = new Random(100);
        int [] arr= new int[30];
        int peakcounter=0;
        for(int i=1; i<29; i++){
            arr[i] = a.nextInt(100);
            if(arr[i]>arr[i+1] && arr[i]>arr[i-1]){
                System.out.println(arr[i] + " : Peak Found");
                peakcounter++;
                }
        }
        int max= arr[0];
        for(int j=1 ; j<29; j++){
            if(arr[j]>max && arr[j]>arr[j-1] && arr[j]>arr[j+1]){
                max=arr[j];
            }
        }
        System.out.println("Largest peak is: " + max);
        System.out.println("Total peaks: "+ peakcounter);
    }
}
