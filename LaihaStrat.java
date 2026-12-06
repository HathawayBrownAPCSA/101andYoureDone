
/**
 * Write a description of class LaihaStrat here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class LaihaStrat implements Strategy
{
    private int curScore;
    private int round;

    public int getScore()
    {
        return curScore;
    }

    public LaihaStrat()
    {
        curScore = 0;
        round = 1;
    }
    public String getStratName()
    {
        return "LaReina!";
    }

    public void processRoll(int roll)
    {
        int multipliedScore = curScore + (roll * 10);

        if (round == 1)
        {
            if (multipliedScore <= 100)
            {
                curScore = multipliedScore;
            }
            else
            {
                curScore += roll;
            }

            round++;
            return;
        }

        if ((round == 2 && multipliedScore < 67) || 
            (round == 3 && multipliedScore < 82) || 
            (round == 4 && multipliedScore < 88) || 
            (round == 5 && multipliedScore < 94) ||
            (round == 6 && multipliedScore < 100))
        {
            curScore = multipliedScore;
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

        
