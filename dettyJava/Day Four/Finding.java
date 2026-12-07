import java.util.Scanner;
public class Finding{
	public static int valueFind (int [] numbers , int userInput){
	
	for (int index = 0 ; index < numbers.length ; index++){

	if (numbers[index] == userInput){
	
	return index;
	}
	
	
	}

  return -1;


}

public static void main(String[] args){
  Scanner input = new Scanner(System.in);
  System.out.print("Enter the number your looking for: ");
  int userInput = input.nextInt();
 
  int[] number ={1, 2, 3, 4, 6, 9,};
  System.out.print(valueFind( number , userInput));



}





}
