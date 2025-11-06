package day13;

public class AccountMain {

	public static void main(String[] args) {

		Account detail = new Account();
		
		detail.setAccount_no(7000350658L);
		detail.setName("Pranav Singh");
		detail.setAmount(32580.65);
		
		System.out.println("Account No: "+detail.getAccount_no());
		System.out.println("Account Holder Name: "+detail.getName());
		System.out.println("Amount: " +"$"+detail.getAmount());
	}

}
