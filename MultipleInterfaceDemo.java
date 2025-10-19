package com.codegnan.oop.interfaces;

public class MultipleInterfaceDemo {
   
	
		public static void main(String[] args) {
			// Create a Human object
			Human john = new Human("John");
			// Create a Robot object
			Robot robot = new Robot("R2D2");
			System.out.println("=== Human Daily Routine ===");
			john.showStatus(); // initial status
			// Simulate daily routine
			john.work();
			john.work();
			john.takeBreak();
			john.eat();
			john.digest();
			john.work();
			john.sleep();
			john.wakeUp();
			john.showStatus();
			System.out.println("=== Robot Operations ===");
			// Simulate robot’s battery usage
			robot.work();
			robot.work();
			robot.work();
			robot.work();
			robot.work();
			robot.work();
			robot.takeBreak();
			robot.charge();
			robot.work();
		}
	}



				