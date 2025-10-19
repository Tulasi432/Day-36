package com.codegnan.oop.interfaces;
	public class Robot implements Workable {
		private String model;
		private int batteryLevel;
		private boolean isWorking;
		// Constructor initializes robot with full battery
		public Robot(String model) {
			this.model = model;
			this.batteryLevel = 100;
			this.isWorking = false;
		}
		// Implementing work() method from Workable
		@Override
		public void work() {
			// Robot can work only if enough battery is left
			if (batteryLevel > 10) {
				isWorking = true;
				batteryLevel -= 15; // working consumes battery
				System.out.println("Robot " + model + " is working. Battery: " + batteryLevel + "%");
			} else {
				System.out.println("Robot " + model + " needs charging!");
			}
		}
		// Implementing takeBreak() method from Workable
		@Override
		public void takeBreak() {
			isWorking = false;
			System.out.println("Robot " + model + " is in standby mode");
		}
		// Extra method unique to Robot
		public void charge() {
			batteryLevel = 100;
			System.out.println("Robot " + model + " is fully charged");
		}
	}




