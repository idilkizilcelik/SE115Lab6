import java.util.Random;
public class Scenario2 {
    public static void main(String[] args) {
        int[] oldArray = new int[15];
        Random a = new Random();
        for (int i = 0; i < oldArray.length; i++) {
            oldArray[i] = a.nextInt(100);
            System.out.print(oldArray[i] + " ");
        }
        System.out.println();
        System.out.println("Now the last element become the first:");
        int [] newArray = returnArray(oldArray);
        for(int z= 0; z<newArray.length ; z++){
            System.out.print(newArray[z] + " ");
        }

    }

    public static int[] returnArray(int[] oldArray) {
        int[] newArray = new int[oldArray.length];
        for (int j = 0; j < newArray.length; j++) {
            newArray[j] = oldArray[j];
        }
        int last = newArray[newArray.length-1];
        for(int d= newArray.length-1; d>0 ; d--){
            newArray[d]= newArray[d-1];
        }
        newArray[0]= last;
        return newArray;
    }
}