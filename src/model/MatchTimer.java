package model;

import java.util.Optional;

public class MatchTimer extends Timer implements ObservableTimer,ObservableExpiringTimer{
	private Optional<TimerObserver> observer = Optional.empty();
	private Optional<ExpiringTimerObserver> expiringObserver = Optional.empty();
	public MatchTimer(long a,long b) {
		super(a,b);
	}
	public MatchTimer(long a,long b,TimerObserver obs,ExpiringTimerObserver obs2) {
		super(a,b);
		addTimerObserver(obs);
		addExpiringTimerObserver(obs2);
	}
	@Override
	protected void onTick() {
		notifyTimerObservers();
	}

	@Override
	protected void onFinish() {
		notifyExpiringTimerObserver();
	}
	@Override
	public void addTimerObserver(TimerObserver observer) {
		if(!this.observer.isPresent()) {
			this.observer = Optional.of(observer);
		}
	}

    @Override
    public void notifyTimerObservers() {
		observer.ifPresent(x -> x.executeOnTimerUpdate(getRemainingTime()));
	}
    @Override
    public void addExpiringTimerObserver(ExpiringTimerObserver observer) {
        if(!this.expiringObserver.isPresent()) {
            this.expiringObserver = Optional.of(observer);
    }
        
    }
    @Override
    public void notifyExpiringTimerObserver() {
        expiringObserver.ifPresent(x -> x.executeOnTimerExpiration()); 
    }

}
