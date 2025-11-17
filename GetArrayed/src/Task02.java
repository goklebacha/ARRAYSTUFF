import java.util.Random;

public class Task02 {
    public static void main(String[] args) {
int[] dataPoints = new int[100];
Random rnd = new Random();
for (int i = 0; i < dataPoints.length; i++); {
            int i = 0;
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        for (int val : dataPoints) {
            System.out.print(val + "");
        }


        System.out.println("\n datapoints have been made with values ranging from 1 to 100");



    }
}
