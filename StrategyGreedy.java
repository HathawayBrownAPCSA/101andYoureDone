
/**
 * Plays 101 and You're Done with a Greedy strategy!
 *
 * @author  APCS-A @ HB  
 * @version 2026-12-01
 */
public class StrategyGreedy implements Strategy
{
    private int curScore;
    private int round;
    
    public StrategyGreedy()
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
        return "Greedy!";
    }
    
    public void processRoll (int roll)
    {
        if ((round == 6) && (curScore + (roll * 10) == 100)) {
            curScore += (roll * 10);
        }
        else if (curScore + (roll * 10) < 100) {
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
