
/**
 * Plays 101 and You're Done with a random strategy!
 *
 * @author  Baheya  
 * @version 2026-12-01
 */
public class FirstStrategy implements Strategy
{
    private int curScore;
    private int round;
    
    public FirstStrategy()
    {
        curScore = 0;
        round = 1;
    }
    
    public int getScore()
    {
        return curScore;
    }
    
    public String getStratName()
    {
        return "Baheya's first strategy!";
    }
    
    public void processRoll (int roll)
    {
        int newTotal = curScore + (roll * 10);

        if (round == 1)
        {
            // Roll 1: Randomly decide whether to multiply or add
            if (Math.random() > 0.5)
            {
                curScore += roll * 10;
            }
            else
            {
                curScore += roll;
            }
        }
        else if (round == 2 && newTotal <= 67)
        {
            curScore += roll * 10;
        }
        else if (round == 3 && newTotal <= 83)
        {
            curScore += roll * 10;
        }
        else if (round == 4 && newTotal <= 89)
        {
            curScore += roll * 10;
        }
        else if (round == 5 && newTotal <= 95)
        {
            curScore += roll * 10;
        }
        else if (round == 6 && newTotal <= 100)
        {
            curScore += roll * 10;
        }
        else
        {
            curScore += roll;
        }

        round++;
    }
    public void reset()
    {
        curScore = 0;
        round = 1;
    }
}