package telran.service;

public class Result {

	private final int place;
	private final int threadNumber;
	private final long time;
	
	
	public Result(int place, int threadNumber, long time) {
		super();
		this.place = place;
		this.threadNumber = threadNumber;
		this.time = time;
	}
	public int getPlace() {
		return place;
	}
	public int getThreadNumber() {
		return threadNumber;
	}
	public long getTime() {
		return time;
	}
	
	

}
