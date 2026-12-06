
/**
 * Plays 101 and You're Done with a good strategy!
 *
 * @author  Avi 
 * @version 2026-12-01
 */
public class StrategyBest implements Strategy
{
    private int curScore;
    private int round;
    private int remainRound;
    
    
    public StrategyBest()
    {
        curScore = 0;
        round = 1;
        remainRound = 5;
    }
    
    public int getScore()
    {
        return curScore;
    }
    
    public String getStratName()
    {
        return "Avi's strategy";
    }
    
    public void processRoll (int roll)
    {
        if ((curScore + (roll * 10) + ((remainRound * 6)-remainRound)) <= 100)  
        {
            curScore += (roll * 10);
        }
        else 
        {
            //if ((remainRound == 2)  && ((curScore + (roll * 10) + ((remainRound * 6) - 2)) <= 100))
            //{
            //    curScore += (roll * 10);
           // }
            //else
           // {
            curScore += roll;
           // }
        }
        
        round++;
        remainRound --;
    }
    
    public void reset()
    {
        curScore = 0;
        round = 1;
        remainRound = 5;
    }
}
