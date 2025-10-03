import java.util.ArrayList;
import java.util.List;

public class UserAccount {
	
	private Long accountno;
	
	private int amount;
	
	private String username;
	
	private List<Transaction> ListOfTransaction;

	public UserAccount(long accountno, String username) {
		
		this.accountno = accountno;
		this.username = username;
		this.amount = 0;
        this.ListOfTransaction = new ArrayList<>(); 
	}
	
	public void addTransaction(Transaction txn) {
	    this.ListOfTransaction.add(txn);
	}


	public Long getAccountno() {
		return accountno;
	}

	public void setAccountno(Long accountno) {
		this.accountno = accountno;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public List<Transaction> getListOfTransaction() {
		return ListOfTransaction;
	}

	public void setListOfTransaction(List<Transaction> listOfTransaction) {
		ListOfTransaction = listOfTransaction;
	}
	

}
