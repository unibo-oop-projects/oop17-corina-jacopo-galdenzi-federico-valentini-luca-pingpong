package utilities;
import java.util.Timer;
import java.util.TimerTask;
public class MatchTimer extends Thread{
	private Timer timer;
	private TimerTask tsk;
	private boolean go = true;
	private static int MSEC_CONST = 1000;
	
	public MatchTimer(int seconds) {
		timer = new Timer(true);
		tsk = new MyTimerTask(seconds);
	}

	@Override
	public void run() {			
			timer.scheduleAtFixedRate(tsk, 0, 1*MSEC_CONST);
		//timer.schedule(tsk,seconds*MSEC_CONST);
	}
	public void pauseThread() {
	
	}
	private class MyTimerTask extends TimerTask{
		int seconds;
		public MyTimerTask (int s) {
			this.seconds = s;
		}
		@Override
		public void run() {
			 System.out.println("Time's :"+seconds--);
			 if(seconds < 0)
				 timer.cancel();
			 }
	}
}
