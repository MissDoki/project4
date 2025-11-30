package application;

import java.util.TimerTask;

public class StopwatchTask extends TimerTask {
	private Stopwatch original;

	public StopwatchTask(Stopwatch original) {
		this.original = original;
	}

	public void run() {
		original.storeTime++;
		original.displayTime();
	}
}
