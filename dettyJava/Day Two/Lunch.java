
import java.util.Scanner;
public class Lunch{
	public static void main (String[] args){
	Scanner input = new Scanner(System.in);

int number = 0;
int secret = 54;
while(number != 54){
	System.out.print("Enter a number : ");
	 number = input.nextInt();
	  if (number == secret){
	    System.out.println("You have hit the jackpot");
	   }
		else if(number > secret){ 
			System.out.println("Your guess is too high , try again");
		}
		else if(number < secret){
			System.out.println("Your guess is too low , try again");
		}
		








}
	}
}
