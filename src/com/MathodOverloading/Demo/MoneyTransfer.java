package com.MathodOverloading.Demo;

public class MoneyTransfer {
	public void transfer(double amount) {
		System.out.println("Transferred Amount: " + amount);
	}
	public void transfer(double amount, String accountNumber) {
		System.out.println("Transferred " + amount + " to Amount: " + accountNumber);
	}
	public void transfer(double amount, String accountNumber, String remarks) {
		System.out.println("Transferred " + amount);
		System.out.println("Amount Number: " + accountNumber);
		System.out.println("Remarks: " + remarks);
	}

	public static void main(String[] args) {
		MoneyTransfer mt = new MoneyTransfer();
		mt.transfer(1000);
		mt.transfer(5000, "SBIN12345");
		mt.transfer(1000, " 327211974", "House Rent");
	}
}
