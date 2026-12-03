
/**
 * The class StrategyTester is used to test Strategies for
 * playing the game 101 and You're Done.
 * 
 * It allows the programmer to test a strategy with random
 * input or with specific input from the keyboard or with
 * a set of inputs from a File
 *
 * @author  Michael Buescher and APCS-A @ HB
 * @version 2026-12-01
 */

import java.io.*;
import java.util.Scanner;

public class StrategyTester
{
    private Strategy strat;
    private Scanner  kbd;
    
    /** Creates a new StrategyTester using the given Strategy
     *  @param  s   the Strategy to use in the tester
     */
    public StrategyTester (Strategy s)
    {
        strat = s;
    }

    /** 
     * Gets input for the game from the user.
     */
    public void runRolls()
    {
        System.out.print("Enter 6 rolls, separated by spaces or by <ENTER>:  ");
        for (int i = 1; i <= 6; i++)  {
            int roll = kbd.nextInt();
            
            // have your Strategy process that roll
            strat.processRoll(roll);
            
            // Report the current score
            System.out.println (roll + " --> " + strat.getScore());
        }
        
        strat.reset();
    }

    /**
     * Reads the rolls from a File, along with an optional brief description
     * 
     * @param   filename   The name of the File containing the rolls
     */
    public void runFile(String fileName)
    {
        // open the file
        File file = new File(fileName);
        Scanner input = null;
        try  {
            input = new Scanner(file);
        }
        catch (FileNotFoundException ex)   {
            System.out.println("*** Cannot open " + fileName + " ***");
            System.exit(1);        // quit the program
        } 

        // read the game plays from the file, one game per line
        while (input.hasNext())  {
            // reset the Strategy to the beginning
            strat.reset();
            
            // read a line, play the game. 
            // Structure: six integers, separated by spaces, followed by short text description
            for (int i = 1; i <= 6; i++)   {
                int roll = input.nextInt();
                strat.processRoll(roll);
                int score = strat.getScore();
                System.out.print(roll + " --> " + score + "  \t");
            }
            //  The description - read it and clear the input line
            String description = input.nextLine();
            System.out.println(description);
            
        }
        

        input.close();

    }

    /** 
     * Runs  numGames  games of 101 and You're Done with random rolls.
     * Reports the details of each game if the parameter  report  is true.
     * Reports final totals and averages always.
     * 
     * @param  numGames   How many random games to play
     * @param  report     Whether to report the details of each game
     */
    public void runRandom(int numGames, boolean report)
    {
        int overs = 0;       // counts the number of times the Stragey went over 100
        int totalScore = 0;  // tracks the total score of non-over games in order to calculate an average
        int perfect = 0;     // counts the number of times that it ended with exactly 100 points
        for (int game = 1; game <= numGames; game++)
        {
            // reset the Strategy to the beginning
            strat.reset();
            int finalScore = 0;
            
            // read a line, play the game. 
            // Structure: six integers, separated by spaces, followed by short text description
            for (int i = 1; i <= 6; i++)   {
                int roll = (int)(Math.random() * 6) + 1;
                strat.processRoll(roll);
                int score = strat.getScore();
                if (report)  {
                    System.out.print(roll + " --> " + score + "  \t");
                }
                if (i == 6)  {
                    finalScore = score;
                }
            }
            if (report) {
                System.out.println();          // start a new line of the report
            }
            
            // Keep track of the results
            if (finalScore > 100) {            // You went over 100
                overs++;
            }
            else {
                totalScore += finalScore;
                if (finalScore == 100) {       // You got a perfect 100
                    perfect++;
                }
            }

        }
        
        // Final reporting
        double average = (double)totalScore / (numGames - overs);
        System.out.println ("\n\n" + numGames + " games played.");
        System.out.println ("Went over 100 " + overs + " times.");
        System.out.println ("Average score in the other " + (numGames - overs) + " games: " + average);
        System.out.println ("Perfect score of 100: " + perfect + " times.");
    }

    public static void main (String[] args)
    {
        // Insert your Strategy name here and uncomment the next two lines
        Strategy myStrat = new StrategyRandom();
        StrategyTester myTester = new StrategyTester(myStrat);

        myTester.kbd = new Scanner(System.in);

        int choice = -1;
        while (choice != 0) {
            System.out.println("\n\n1   Enter rolls from keyboard " +
                "\n2   Read rolls from a File " +
                "\n3   Run random rolls " +
                "\n0   Finish and close");
            choice = myTester.kbd.nextInt();
            String temp = myTester.kbd.nextLine();   // clears the input line; doesn't actually read

            switch (choice) 
            {
                case 1:
                    myTester.runRolls();
                    break;
                case 2:
                    System.out.print("File name : ");
                    String fname = myTester.kbd.nextLine();    // NOW it is reading the file name!
                    myTester.runFile(fname);
                    break;
                case 3:
                    System.out.print("How many games?  ");
                    int numGames = myTester.kbd.nextInt();
                    temp = myTester.kbd.nextLine();   // clears the input line; doesn't actually read

                    System.out.print("Report each game's details (y/n)? ");
                    String rep = myTester.kbd.nextLine();
                    char first = rep.charAt(0);
                    boolean report = (first == 'y' || first == 'Y');

                    myTester.runRandom(numGames, report);
                    break;
            }
        }

        System.out.println("\n\nThank you! It has been a pleasure playing dice with you.");
        myTester.kbd.close();
    }
}
