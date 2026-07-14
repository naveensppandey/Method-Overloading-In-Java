package BankingApplication;
/* SBI Interest = 6.5 %
 * HDFC Interest = 7% */
    

class Bank {
	public void calculateInterest() {
		System.out.println("General Interest Calculation");
	}
}
class SBI extends Bank {
	@Override
	public void calculateInterest() {
		System.out.println("SBI Interest = 6.6%");
	}
}
class HDFC extends Bank {
	@Override
	public void calculateInterest() {
		System.out.println("HDFC Interest = 7.0%");
	}
}
	
public class BankTest {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SBI sbi = new SBI();
		sbi.calculateInterest();
		
		HDFC hdfc = new HDFC();
		hdfc.calculateInterest();

	}

}
