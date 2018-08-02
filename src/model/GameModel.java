package model;

import java.util.Timer;
import java.util.TimerTask;

import memento.MementoPanelChange;
import utilities.MatchTimer;

public class GameModel {
	private MementoPanelChange memento;
	private model.Timer timer;
	public GameModel() {
		this.memento = new MementoPanelChange();
	}
	
	public void savePreviousPanelName(String panelName) {
		memento.savePanelName(new String(panelName));
	}
	public String getPreviousPanelName() {
		return new String(memento.getPreviousPanelName());
	}
	public void startMatchTimer(int seconds) {
		timer = new TimerImpl(1000,1000*seconds);
		timer.start();	
		Timer t = new Timer();
		t.schedule(new TimerTask() {
			
			@Override
			public void run() {
				timer.pause();
				try {
					Thread.sleep(5000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				timer.resume();
			}
		}, 3000);
	}
	public int getRemainingTime() {
		return (int)timer.getRemainingTime();
	}
	/*public void startMatchTimer(int seconds) {
		if(timerThread== null || !timerThread.isAlive()) {
			if(timerThread== null ) {
				System.out.println("era null");
			}else if(!timerThread.isAlive()) {
				System.out.println("non era vivo");
			}
			timerThread = new MatchTimer(seconds);
			timerThread.start();
			if(i==0) {
				i=1;
				Timer t = new Timer();
				t.schedule(new TimerTask() {
					
					@Override
					public void run() {
						pauseMatchTimer();
						
					}
				}, 3000);
			}
			
			
		}
		else {
			System.out.println("svegliati");
			timerThread.notify();
		}
	}*/
	public void pauseMatchTimer() {
		timer.pause();
	}
	public void resumeMatchTimer() {
		timer.resume();
	}
	
		
}

