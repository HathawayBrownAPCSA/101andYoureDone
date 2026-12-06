
/**
 * Write a description of class MahakStrat here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MahakStrat implements Strategy
{
    // instance variables - replace the example below with your own
    private int curScore;
    private int round;

    public MahakStrat()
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
        return "Mahak's Strategy";
    }
    
    public void processRoll(int roll)
    {
        if (round == 1)
        {
            curScore += roll;
        }
    
        else if (round > 1 && round < 6)
        {
            if (roll <= 5)
            {
               curScore += (roll * 10); 
            }
            else 
            {
               curScore += (roll);
            }
        }
        else  /// round 6
        {
            if (curScore + (roll * 10) > 100) {
                curScore += roll;
            }
            else {
                curScore += (roll * 10);
            }
        }
        round++;
    }
    public void reset()
    {
        curScore = 0;
        round = 1;
    }
}