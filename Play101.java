
/**
 * Has several strageties compete against each other in the
 * game "101 and You're Done"
 *
 * @author  APCS-A @ HB
 * @version 2026-12
 */

import java.util.Scanner;
import java.util.ArrayList;

public class Play101
{
    private ArrayList<StratStats> strategies;   // the strategies competing 

    /** 
     * The constructor loads several Strategies into the list
     */
    public Play101()
    {
        strategies = new ArrayList<StratStats>();

        strategies.add(new StratStats(new StrategyRandom()));
        strategies.add(new StratStats(new StrategyGreedy()));
    }

    public void playOneRoundRandom(boolean report)
    {
        // Reset all Strategies to get ready for the round
        for (int i = 0; i < strategies.size(); i++) {
            strategies.get(i).getStrat().reset();
        }

        // Play the round: 6 rolls, send each roll to every Strategy
        for (int i = 1; i <= 6; i++)
        {
            // roll the dice 6 times
            int roll = (int)(Math.random() * 6) + 1;
            for (int s = 0; s < strategies.size(); s++) {
                strategies.get(s).getStrat().processRoll(roll);
            }
        }

        // add the game to the list of overs, perfects, and justplain wins
        for (int s = 0; s < strategies.size(); s++) {
            strategies.get(s).addGame(strategies.get(s).getStrat().getScore());
        }

        // Print each Strategy's score, if requestd
        if (report) {
            for (int i = 0; i < strategies.size(); i++) {
                System.out.print (strategies.get(i).getStrat().getScore() + "\t");
            }
            System.out.println();
        }

        // Determine the high score and how many times it occurs
        int high = 0;   // all scores will be positive
        int highCount = 0;
        for (int i = 0; i < strategies.size(); i++) {
            int score = strategies.get(i).getStrat().getScore();
            if (score == high) {
                highCount++;
            }
            else if ((score <= 100) && (score > high)) {
                high = score;
                highCount = 1;
            }
        }

        // Find who the winner is, or winners if it's a tie.
        // Have those Strategies up their stats.
        for (int i = 0; i < strategies.size(); i++)  {
            if (strategies.get(i).getStrat().getScore() == high) {
                if (highCount == 1) {
                    strategies.get(i).addWin();
                }
                else {
                    strategies.get(i).addTie();
                }
            }
            else {
                strategies.get(i).addLoss();
            }
        }

    }

    /** 
     * Plays many random rounds. If the number of rounds is <= 20,
     * prints the report for each round.
     */
    public void playManyRandom(int numRounds)
    {
        if (numRounds <= 20) {
            for (int s = 0; s < strategies.size(); s++)  {
                System.out.print(strategies.get(s).getStrat().getStratName().substring(0, 6) + "\t");
            }
            System.out.println();
            for (int i = 1; i <= numRounds; i++) {
                playOneRoundRandom(true);
            }
        }  else {
            for (int i = 1; i <= numRounds; i++) {
                playOneRoundRandom(false);
            }
        }

        // Print the results
        for (int s = 0; s < strategies.size(); s++)  {
            System.out.println(strategies.get(s).toString() + "\n\n");
        }
    }

    public void playManyFromFile(String filename)
    {

    }

    public void resetTotals()
    {
        for (int s = 0; s < strategies.size(); s++) {
            strategies.get(s).resetTotals();
        }
    }
    // ---------------------------------------------
    //    main
    // ---------------------------------------------
    public static void main(String[] args)
    {
        Play101 match101 = new Play101();

        match101.resetTotals();
        match101.playManyRandom(10);
        match101.resetTotals();
        match101.playManyRandom(1000);
    }
}
