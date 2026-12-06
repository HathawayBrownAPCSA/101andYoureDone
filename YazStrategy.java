
/**
 * Write a description of class YazStrategy here.
 *
 * @Yaz 
 * @version 10-2-2026
 */
public class YazStrategy implements Strategy
{
    // instance variables - replace the example below with your own
    private int curScore;
    private int round;

    /**
     * Constructor for objects of class YazStrategy
     */
    public YazStrategy()
    {
        // initialise instance variables
        curScore = 0;
        round = 1;
    }

    public int getScore()
    {
        return curScore;
    }

    public String getStratName()
    {
        return "Yaz's Strategy";
    }

    public void processRoll (int roll)
    {

        if (round == 1)
        {
            curScore = roll * 10;

        }

        if (round == 2)
        {
            if (curScore > 10 && curScore < 20)
            {
                curScore += roll * 10;
            }

            else 
            {
                curScore += roll;
            }
        }

        if (round == 3)
        {
            curScore += roll;

        }

        if (round == 4)

        {
            if (roll >= 3)
            {
                curScore += roll;
            }

            if (roll <= 2)
            {
                curScore += roll * 10;
            }
        }

        if (round == 5 && curScore > 20)
        {
            curScore += roll;

        }
        
        if (round == 5 && curScore < 20)
        {
            curScore += roll * 10;

        }

        if (round == 6)
        {
            curScore += roll;
        }

        round ++;

    }


    public void reset()
    {
        curScore = 0;
        round = 1;
    }

}

