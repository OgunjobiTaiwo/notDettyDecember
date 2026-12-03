
console.log(`
	ATM MENU
1.Deposit
2.Withdraw
3.Check balance
99.Exit
`);

const prompt = require('prompt-sync')();
let userInput= Number(prompt("Choose number between 1 to 3(99 to exit): "));

let amount = 0;
let value = 0;
let balance = 1000;



while(userInput !== 99){
	switch(userInput){
	case 1:
	amount = Number(prompt("Enter amount to be deposited: "));
	balance = balance + amount;
	console.log(balance + " total balance after" + amount +"deposit");
	break;
	
	case 2: 
	value =Number(prompt("Enter amount to be withdrawn: "));
		if (value > balance){
			console.log("Insufficient funds" +"This is the amount in your account" + balance);
		}
		else{
		balance = balance - value ;
			console.log("Withdrawal Sucessful!");
			console.log("Remainig balance" + balance);
		}
		break;
		
	case 3:
	console.log("Current balance is : " + balance);
	break;
	default:
		System.out.print("Invalid option. Please choose 1, 2, 3 or 99.");
	
	break;
}
userInput = Number(prompt("Choose another option(99 to exit): "));
}
console.log("Thank you for using our ATM");



      


      

