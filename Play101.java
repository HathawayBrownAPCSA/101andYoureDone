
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
    private ArrayList<Strategy> strategies;
    
    /** 
     * The constructor loads several Strategies into the list
     */
    public Play101()
    {
        strategies = new ArrayList<Strategy>();
    }
    
    public void playOneRoundRandom()
    {
        for (int i = 1; i <= 6; i++)
        {
            int roll = (int)(Math.random() * 6) + 1;
            for (Strategy st : strategies) {
                st.processRoll(roll);
                
            }
        }
    }
    
    public void playManyRandom()
    {
        
    }
    
    public void playManyFromFile(String filename)
    {
        
    }
}
