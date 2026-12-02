import java.util.Scanner;
public class Lunch {
  public static void main(String[] args){
  Scanner input = new Scanner(System.in);
  
int userInput  = 0;
int count = 0;
int [] store = new int [10];

while (userInput != 22){
	System.out.print("Enter a number: ");
	userInput = input.nextInt();
	if (userInput < 2 || userInput > 14){
   System.out.println("invalid  ");
	}
	else{
	store[count] = userInput;
	count++;
	}
}

for(int counter = 0 ; counter < store.length ; counter++){
	for(int symbol = 0 ; symbol < store[counter] ; symbol++){
		System.out.print("*"); 
	}
	  		System.out.println(); 
	}

}
}




































 
