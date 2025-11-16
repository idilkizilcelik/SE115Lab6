public class Scenario1 {
    public static int[] expandRoster(int[] oldRoster, int newSize) {
        int[] newRoster = new int[newSize];

        for (int i = 0; i < oldRoster.length; i++) {
            newRoster[i] = oldRoster[i];
        }

        return newRoster;
    }

    public static void main(String[] args) {
        int[] oldRoster = new int[20];
        for (int i = 0; i < oldRoster.length; i++) {
            oldRoster[i] = 1000 + i;
        }

        int newSize = 42;
        int[] newRoster = expandRoster(oldRoster, newSize);

          for(int i = 0; i<newRoster.length; i++){
              System.out.println(newRoster[i]);
          }
    }
}
