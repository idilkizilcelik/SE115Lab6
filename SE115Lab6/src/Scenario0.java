public class Scenario0 {
    public static void main(String[] args){
        int [] myArr = {4, 8, 15,23, 42};
        int a= myArr.length-1;
        System.out.println("Length of array is "+ myArr.length);
        System.out.println("The first element is " + myArr[0]);
        System.out.println("The third element is " + myArr[2] );
        System.out.println("Index number of the last element is " + a);
        //Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 5
        //	at Main.main(Main.java:9)
    }
        }