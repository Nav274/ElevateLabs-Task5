import java.util.ArrayList;
import java.util.List;

public class Account {
	
	static List<UserAccount> Users = new ArrayList<>();;
	
	public static void createaccount(long accountno, String username) {
		UserAccount createdUser = new UserAccount(accountno, username);
		Users.add(createdUser);
		System.out.println("Account opened successfully");
	}
	
	
	public static void withdraw(int amount, long accountno) {
		for(UserAccount user : Users) {	
			if(user.getAccountno() == accountno) {			
				if(user.getAmount()>amount) {
					user.setAmount(user.getAmount()-amount);
					System.out.println("withdrawn successfully");
					Transaction txn = new Transaction();
	                txn.setDebit("Debited: Rs"+amount);
	                txn.setCredit("Credited: none"); 
	                user.addTransaction(txn); 
			        return;
				}		
			}
		}
		System.out.println("insufficient balance");
	}
	
	
	public static void deposit(int amount, long accountno) {
	
		UserAccount user = findUser(accountno);
		System.out.println(user);
		if(user!=null) {
			user.setAmount(user.getAmount()+amount);
			System.out.println("deposited sucessfully");
			Transaction txn = new Transaction();
	        txn.setCredit("Credited: Rs" + amount);
	        txn.setDebit("Debited: none");
	        user.addTransaction(txn); 
			return;
		}
		
		System.out.println("cannot deposit");

	}
	
	
	public static UserAccount findUser(Long accountno) {
		for(UserAccount user : Users) {
			if(user.getAccountno().equals(accountno)) {
				return user;
			}
		}
		return null;
	}
}