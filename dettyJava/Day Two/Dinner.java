import java.util.Scanner;
public class Dinner{
	public static int negativeNumber(int[] number){
	
	int negative = 0;
	for (int index = 0 ; index < number.length ; index++){
		if(number[index] < 0){
			negative++;
		}
	
	}
	return negative ;
	
	}
	public static void main(String[] args){
	int[] numbers = { 10 , -3 , -7 , 2 , 5};
	
	System.out.println( " Negative numbers in the array" +" " + negativeNumber(numbers));
	
	}
}
