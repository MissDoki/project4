package application;

import java.util.Timer;

import javafx.scene.text.Text;

public class Stopwatch {
	private Text timerText;
	Timer timer = new Timer();
	int storeTime = 0;

	public Stopwatch(Text timerText) {
		this.timerText = timerText;
	}

	public void start() {
		timer = new Timer();
		timer.scheduleAtFixedRate(new StopwatchTask(this), 1000, 1000);
		displayTime();
	}

	public void stop() {
		timer.cancel();
		displayTime();
	}

	public void reset() {
		storeTime = 0;
		displayTime();
	}

	public void displayTime() {
		int seconds = storeTime;
		int minutes = 0;
		while (seconds >= 60) {
			seconds -= 60;
			minutes ++;
		}
		timerText.setText(minutes + "." + seconds);
	}
}
