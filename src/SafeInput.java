import java.util.Scanner;

public class SafeInput {
    /**
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String
            prompt) {
        Scanner in = new Scanner(System.in);
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do {
            System.out.print("\n" + prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        } while (retString.isEmpty());
        return retString;
    }


    public static int getInt(Scanner pipe, String prompt) {
        int retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine();
                done = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("You must inter a valid integer, not " + trash + ".");
            }
        } while (!done);

        return retVal;

    }


    public static double getDouble(Scanner pipe, String prompt) {
        double goDo = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextDouble()) {
                goDo = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("You must inter a valid integer, not " + trash + ".");
            }
        } while (!done);

        return goDo;

    }

    public static int getRangedInt(Scanner pipe, int
            Low, int High, String prompt) {
        int useNum = 0;
        String trash = "";
        boolean done = false;
        do {
            System.out.print(prompt + ": ");

            if (pipe.hasNextInt()) {
                useNum = pipe.nextInt();
                pipe.nextLine();

                if (useNum < Low) {
                    System.out.println("You're aiming too low!");
                } else if (useNum > High) {
                    System.out.println("You're aiming too high!");
                } else {
                    System.out.println("Yes, " + useNum + " is within range!");
                    done = true;
                }
            } else {
                trash = pipe.nextLine();
                System.out.println(
                        "You must enter a valid integer, not " + trash + "."
                );
            }

        } while (!done);

        return useNum;
    }

    public static double getRangedDouble(Scanner pipe, double low, double high, String
            prompt) {
        double useDub = 0;
        String trash = "";
        boolean done = false;
        do {
            System.out.print(prompt + ": ");

            if (pipe.hasNextDouble()) {
                useDub = pipe.nextDouble();
                pipe.nextLine();

                if (useDub < low) {
                    System.out.println("You're aiming too low!");
                } else if (useDub > high) {
                    System.out.println("You're aiming too high!");
                } else {
                    System.out.println("Yes, " + useDub + " is within range!");
                    done = true;
                }
            } else {
                trash = pipe.nextLine();
                System.out.println(
                        "You must enter a valid integer, not " + trash + "."
                );
            }

        } while (!done);

        return useDub;

    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response;

        do
        {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine();

            if (response.equalsIgnoreCase("y") || (response.equalsIgnoreCase("yes")))
            {
                return true;
            }
            else if (response.equalsIgnoreCase("n") || (response.equalsIgnoreCase("no")))
            {
                return false;
            }
            else
            {
                System.out.println("Invalid input. Yes or no.");
            }

        } while (true);
    }

    public static String getRegExString(Scanner pipe, String
            prompt, String regEx){

        String response;
        boolean done = false;

        do{
            System.out.print(prompt + ": ");
            response = pipe.nextLine();

            if(response.matches(regEx)){

                System.out.println("Input received!");
                done = true;
            }
            else {
                System.out.println("Invalid input. You must enter input with " + regEx + ".");
        }
        }while (!done);

        return response;
    }

}

