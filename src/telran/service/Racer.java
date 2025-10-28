package telran.service;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class Racer extends Thread{
	
	private final static int MIN_SLEEP = 2;
	private final static int MAX_SLEEP = 5;
//	public static int winner1 = 0;
//	public static int winner2 = 0;
//	public static int winner3 = 0;
//    static boolean isWinner1 = false;
//    static boolean isWinner2 = false;
//    static boolean isWinner3 = false;
//    public static Long time1;
//    public static Long time2;
//    public static Long time3;
    
	public static Result[] results;

	private static final AtomicInteger placeCounter = new AtomicInteger(0);
	private static final Object lock = new Object(); 
	private long startTime;
    private long finishTime;

    int id = 0;
	int distance = 0;
	
	Random random = new Random();

	public Racer(int id, int distance) {
		super();
		this.id = id;
		this.distance = distance;
	}
	
	@Override
	public void run() {
		startTime = System.currentTimeMillis();
		for (int i = 1; i <= distance; i++) {
			System.out.println("Thread: " + id + " step " + i + " nanoTime: " + System.currentTimeMillis());
			try {
				Thread.sleep(random.nextInt(MAX_SLEEP - MIN_SLEEP + 1) + MIN_SLEEP);
			} catch (InterruptedException e) {
			}
		}
		finishTime = System.currentTimeMillis();
		int place = placeCounter.incrementAndGet();
		long time = finishTime - startTime;
		
		 
		synchronized (lock) {
			
			results[place - 1] = new Result(place, id, time);
		
			if(place <=3) {
			System.out.println("\nThread #" + id + " finished "+ place + " millisTime" + time + "\n");
			}
		}
		
//		if (!isWinner1) { 
//	        isWinner1 = true;
//	        winner1 = id;
//	        time1 = System.currentTimeMillis();
//	        System.out.println("\nThread #" + id + " finished FIRST!" + " millisTime" + time1 + "\n");
//	    }
//		else if (isWinner1 && !isWinner2) { 
//	        isWinner2 = true;
//	        winner2 = id;
//	        time2 = System.currentTimeMillis();
//	        System.out.println("\nThread #" + id + " finished SECOND!" + " millisTime" + time2 + "\n");
//	    }
//		else if (isWinner1 && !isWinner3) { 
//	        isWinner3 = true;
//	        winner3 = id;
//	        time3 = System.currentTimeMillis();
//	        System.out.println("\nThread #" + id + " finished THIRD!" + " millisTime" + time3 + "\n");
//	    }
		
	}
	
	

}
