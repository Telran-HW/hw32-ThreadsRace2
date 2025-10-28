package telran;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import telran.service.Racer;
import telran.service.Result;

public class RaceAppl {

	public static void main(String[] args) {
		
		try (Scanner scanner = new Scanner(System.in)) {
			
			System.out.print("Enter number >0 of threads: ");
			int numberOfRacers = scanner.nextInt();
			System.out.print("Enter distance >0: ");
			int distance = scanner.nextInt();

			Racer.results = new Result[numberOfRacers];
			
			List<Racer> racers = new ArrayList<>();
			for (int i = 0; i < numberOfRacers; i++) {
			
				Racer racer = new Racer(i+1, distance);
				
				racers.add(racer);
				racer.start();
			}
			 
			for (Racer racer : racers) {
				try {
					racer.join();
				
				} catch (InterruptedException e) {
				}
			}
		}
		for (int i = 0; i < 3; i++) {
			System.out.println("\nPlace " + Racer.results[i].getPlace()+ " thread-number " + Racer.results[i].getThreadNumber()+ "  time "+ Racer.results[i].getTime());

		}
		
//		System.out.println("\nPlace      " + "thread-number     " + " time      ");
//		System.out.println("\nfirst " + "      " +Racer.winner1 + "   	   " + Racer.time1);
//		System.out.println("\nsecond" + "      " +Racer.winner2 + "   	   " +Racer.time2);
//		System.out.println("\nthird" + "      " +Racer.winner3 + "    	   " +Racer.time3);

	}


}
