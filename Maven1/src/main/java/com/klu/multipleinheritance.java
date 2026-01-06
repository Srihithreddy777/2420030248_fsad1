package com.klu;
class vehicle{
	void ride() {
		System.out.println("the vehicle started");
	}
}
class car extends vehicle{
	void start() {
		System.out.println("car is starting");
	}
}
class electriccar extends car{
	void charge() {
		System.out.println("car is charging");
	}
}
public class multipleinheritance {
  public static void main(String args[]) {
	 electriccar cars=new electriccar();
	  cars.ride();
	  cars.start();
	  cars.charge();
  }
}
