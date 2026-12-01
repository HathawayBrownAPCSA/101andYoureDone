
/**
 * Plays 101 and You're Done with a random strategy!
 *
 * @author  APCS-A @ HB  
 * @version 2026-12-01
 */
public class StrategyRandom implements Strategy
{
    private int curScore;
    private int round;
    
    public StrategyRandom()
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
        return "Random!";
    }
    
    public void processRoll (int roll)
    {
        if (Math.random() > 0.5)  {
            curScore += (roll * 10);
        }
        else {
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
