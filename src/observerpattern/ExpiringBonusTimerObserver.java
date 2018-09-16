package src.observerpattern;

import src.model.BonusStrategy;
/**
 * 
 * @author Jacopo Corina
 *
 */
public interface ExpiringBonusTimerObserver {
    /**
     * 
     * @param bs the bonus strategy to apply when a bonus expires
     */
    void executeOnBonusTimerExpiration(BonusStrategy bs);
}
