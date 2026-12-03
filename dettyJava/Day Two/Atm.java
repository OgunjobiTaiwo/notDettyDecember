import java.util.Scanner;
public class Atm{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);



System.out.print("""
		ATM MENU
1. Deposit
2. Withdraw
3. Check balance
99 . Exit


""");

System.out.print("Choose number between 1 to 3(99 to exit) : ");
int userInput = input.nextInt();

int amount=0;
int value=0;
int balance = 1000;
while (userInput != 99){

switch(userInput){
	case 1 :
	System.out.print(" Enter amount to be deposited: ");
	 amount = input.nextInt();
	balance = balance + amount;
	System.out.println(balance + " total balance after" + amount +"deposit");
	break;
	case 2:
	System.out.print("Enter amount to be withdrawn: ");
	value = input.nextInt();
		if (value > balance){
			System.out.print("Insufficient funds" +"This is the amount in your account" + balance );
	}
	else{
	balance = balance - value;
	System.out.println("Withdrawal Suceesful!");
	System.out.println("Remaining balanace " + balance);
	}
	break;
	case 3:
	System.out.print("current balance is : " + balance);
	break;
	default:
		System.out.print("Invalid option. Please choose 1, 2, 3 or 99.");
	
	break;
	
	}
	System.out.print("\n choose another option(99 to exit): ");
	userInput = input.nextInt();
}

  }
}
			
	
	
	
	
	


 
