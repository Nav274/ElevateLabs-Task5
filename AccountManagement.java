import java.util.List;
import java.util.Scanner;

public class AccountManagement {
	
	public static void main(String[] args) {
		
		int choice=0;
		
		do {
			
			Scanner sc = new Scanner(System.in);
			
			System.out.println("----------------");
			System.out.println("1. Open new Account");
			System.out.println("2. Deposit Amount");
			System.out.println("3. Withdraw Amount");
			System.out.println("4. Check balance");
			System.out.println("5. Transaction history");
			System.out.println("6. Exit");
			
			System.out.println("Enter your choice");
			choice = sc.nextInt();
			
			long accountno; String username; int amount;
			
			switch(choice) {
			
				case 1: System.out.println("Enter unique accountno");
						accountno = sc.nextLong();
						System.out.println("Enter your name");
						username = sc.next();
						
						Account.createaccount(accountno, username);
						
				break;
				case 2: System.out.println("Enter your accountno"); 
						accountno = sc.nextLong();
						System.out.println("Enter amount to deposit");
						amount = sc.nextInt();
						
						Account.deposit(amount, accountno);
						
				break;
				case 3: System.out.println("Enter your accountno");
						accountno = sc.nextLong();
						System.out.println("Enter amount to withdraw");
						amount = sc.nextInt();
						
						Account.withdraw(amount, accountno);
						
				break;
				case 4: System.out.println("Enter account number");
						accountno = sc.nextLong();
						
						UserAccount user = Account.findUser(accountno);
						
						if(user==null) {
							System.out.println("User not found");
						}
						System.out.println("Balance: Rs"+user.getAmount());
				break;
				case 5:	System.out.println("Enter account number:");
				    	accountno = sc.nextLong();
				    	user = Account.findUser(accountno);
				    	if(user == null) {
				    		System.out.println("User not found");
				    	} else {
				        List<Transaction> history = user.getListOfTransaction();
				        if(history == null || history.isEmpty()) {
				            System.out.println("No transaction history.");
				        } else {
				        System.out.println("Transaction History:");
				           	for(Transaction txn : user.getListOfTransaction()) {
				           		System.out.println( txn.getCredit() +  txn.getDebit());
				            }
				        }
				    }
				break;
				case 6: System.out.println("Exited");
						System.out.println("----------------");
			}
			
		}while(choice!=6);
	}

}

