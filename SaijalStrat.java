
/**
 * Write a description of class SaijalStrat here.
 *
 * @author Saijal and Mahak and Yaz
 * @version 2026-12-02
 */
public class SaijalStrat implements Strategy
{
    // instance variables - replace the example below with your own
    private int curScore;
    private int round;

    /**
     * Constructor for objects of class SaijalStrat
     */
    public SaijalStrat()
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
        return "Saijal's Strategy";
    }
    
    public void processRoll (int roll)
    { 
        if (round == 1 && roll >= 4)
        {
            curScore += roll * 10;
        }
        else if (round == 2 && roll < 3)
        {
            curScore += roll * 10;
        }
        else if (round == 3 && roll <= 3)
        {
            curScore += roll * 10;
        }
        else if (round == 4 && roll < 3 )
        {
            curScore += roll * 10;
        }
        else if (round == 5 && roll < 2)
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