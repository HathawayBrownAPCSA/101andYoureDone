
/**
 * The framework for a Strategy to play 101 and You're Done
 *
 * @author  APCS-A @ HB
 * @version 2026-12
 */
public interface Strategy
{
    /**
     * Gets the name of the Strategy for printing purposes
     * 
     * @return   the name of the Strategy
     */
    public String getStratName();
    
    /**
     *  Processes the die roll represented by the parameter roll.
     *  Adds either (roll) or (10 * roll) to the running total,
     *  depending on the algorithm implemented.
     *  
     *  @param   roll  An integer 1 .. 6 representing a die roll
     */
    public void processRoll(int roll);
    
    /**
     *  Returns the current total score for the Strategy
     *  
     *  @ return  the current total score 
     */
    public int getScore();
    
    /**
     *  Writes a one-line report showing the Strategy name
     *  and the current score.
     */
    public void reset();
    
}
