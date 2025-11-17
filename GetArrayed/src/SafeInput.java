import java.util.Scanner;
public class SafeInput {

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                if (retVal >= low && retVal <= high)
                {
                    valid = true;
                }
                else
                {
                    System.out.println("Input out of range. Try again.");
                }
            }
            else
            {
                System.out.println("Invalid input. Please enter an integer.");
            }
            pipe.nextLine();
        } while (!valid);
        return retVal;
    }










}
