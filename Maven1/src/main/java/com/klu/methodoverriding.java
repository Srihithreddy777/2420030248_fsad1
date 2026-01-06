package com.klu;
class Bank{
	double interest() {
		return 0.0;
	}
	
}
class SBI extends Bank{
	@Override
	double interest() {
		return 8.0;
	}
}
class HDFC extends Bank{
	@Override
	double interest() {
		return 7.5;
	}
}
public class methodoverriding {
public static void main(String args[]) {
	Bank b1=new SBI();
	Bank b2=new HDFC();
	System.out.println("the interest rate of sbi is: "+b1.interest()+"%");
	System.out.println("the interest rate of hdfc is: "+b2.interest()+"%");
}
}
