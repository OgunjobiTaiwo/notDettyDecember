import java.util.Scanner;
public class PizzaWahala{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	
	System.out.print("""
Pizza type\tNumber of Slices\tPrice per box
1.Sapa Size\t4\t2,500
2.Small Money\t6\t2,900
3.Big boys\t8\t4,000
4.Odogwu \t12\t5,200
	""");
	
	System.out.print("Enter the number of guests: ");
	int userInput = input.nextInt();
	System.out.print("Make a choice between 1 to 4: ");
	int  userChoice =input.nextInt();
	
	switch(userChoice){
	
	  case (1):
	  
	      int sapaSize = (userInput) / 4 ;
	      if(userInput % 4 != 0){
	        sapaSize++;
	        }
	      System.out.println("Number of boxes of pizza to buy: "  + sapaSize);
	      int totalSapaSlice = 4 * sapaSize;
	      int leftOverSlice = totalSapaSlice - userInput;
	      System.out.println("Number of slices left: "  + leftOverSlice);
	      int totalPrice = sapaSize * 2500;
	      System.out.print("Total price: "+ totalPrice);
	  break; 
	  case(2):
	      int smallMoney = (userInput)/ 6;
	      if(userInput % 6 != 0){
	        smallMoney++;
	        }
	      System.out.println("Number of boxes of pizza to buy: " + smallMoney);
	      int totalSmallSlice = 6 * smallMoney;
	      int leftSmallSlice = totalSmallSlice - userInput;
	      System.out.println("Number of slices left: "  + leftSmallSlice);
	      int totalMoney = smallMoney * 2900;
	      System.out.print("Total price: "+ totalMoney);
	  break;
	  case(3):
	      int bigBoys=( userInput) / 8;
	      if(userInput % 8!= 0){
	        bigBoys++;
	        }
	      System.out.println("Number of boxes of pizza to buy: " + bigBoys); 
	      int totalBigSlice = 8 *bigBoys ;
	      int leftBigSlice = totalBigSlice - userInput;
	      System.out.println("Number of slices left: "  + leftBigSlice);
	      int totalBoys = bigBoys * 4000;
	      System.out.print("Total price: "+ totalBoys);
	  break;
	  case(4):
	      int odogwu = (userInput)/ 12;
	      if(userInput % 12 != 0){
	        odogwu++;
	        }
	      System.out.println("Number of boxes of pizza to buy: " + odogwu);
	      int totalOdogwuSlice = 12 * odogwu ;
	      int leftOdogwuSlice = totalOdogwuSlice - userInput;
	      System.out.println("Number of slices left: "  + leftOdogwuSlice);
	      int totalOdogwu = odogwu * 5200;
	      System.out.print("Total price: "+ totalOdogwu);
	  break;
	    
	}
	}

}

