package com.codegnan.oop.interfaces;


	public class Human implements Workable, Eatable, Sleepable {
		private String name;
		private boolean isAwake;
		private boolean isWorking;
		private int energyLevel;
		
		public Human(String name) {
			this.name = name;
			this.isAwake = true;
			this.isWorking = false;
			this.energyLevel = 100;
		}

			
			public void work() {
				// Human can work only if awake and has sufficient energy
				if (isAwake && energyLevel > 20) {
					isWorking = true;
					energyLevel -= 20; // working reduces energy
					System.out.println(name + " is working. Energy level: " + energyLevel);
				} else {
					System.out.println(name + " is too tired to work!");
				}
			}
			@Override
			public void takeBreak() {
				// Taking a break restores a small amount of energy
				if (isWorking) {
					isWorking = false;
					energyLevel += 10;
					System.out.println(name + " is taking a break. Energy level: " + energyLevel);
				}
			}
			
			@Override
			public void eat() {
				// Eating increases energy
				energyLevel += 30;
				if (energyLevel > 100)
					energyLevel = 100; // cap at 100
				System.out.println(name + " is eating. Energy level: " + energyLevel);
			}
			@Override
			public void digest() {
				System.out.println(name + " is digesting food");
			}
			
			@Override
			public void sleep() {
				// Sleeping resets energy and stops working
				isAwake = false;
				isWorking = false;
				energyLevel = 100;
				System.out.println(name + " is sleeping. Energy restored to: " + energyLevel);
			}
			@Override
			public void wakeUp() {
				isAwake = true;
				System.out.println(name + " woke up refreshed!");
			}
			
			public void showStatus() {
				System.out.println("=== " + name + "'s Status ===");
				System.out.println("Awake: " + isAwake);
				System.out.println("Working: " + isWorking);
				System.out.println("Energy: " + energyLevel);
				System.out.println();
			
		}


	
		
			}
			