import java.util.Random;
import java.util.Scanner;

public class Task06 {
    public static void main(String[] args) {
        int[] dataPoints = new int[100];



        Random rnd = new Random();
        for (int i = 0; i < dataPoints.length; i++)
        {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }


        for (int i = 0; i < dataPoints.length; i++)
        {
            if (i < dataPoints.length - 1) {
                System.out.print(dataPoints[i] + " | ");
            } else {
                System.out.print(dataPoints[i]);
            }
        }

        int sum = 0;
        for (int value : dataPoints)
        {
            sum +=value;
        }

        double average = (double) sum / dataPoints.length;

        System.out.println("\n The sum of all of the values in dataPoints is: " + sum);
        System.out.printf("The average of the values in dataPoints is : %.2f%n", average);

        Scanner in = new Scanner(System.in);

        int userValue = SafeInput.getRangedInt(
                in,
                "Enter an integer value between 1 and 100",
                1,
                100
        );
        System.out.println("You entered " + userValue);

        int count = 0;
        for (int value : dataPoints)
        {
         if (value == userValue)
         {
          count++;
         }
        }

        if (count == 0)
        {
            System.out.println("The value" + userValue + "Cannont be found");
        }
        else
        {
            System.out.println("The value" + userValue + "Can be found" + count +
                    (count == 1 ? "time" : "times") + "in the array.");
        }





    }

}
