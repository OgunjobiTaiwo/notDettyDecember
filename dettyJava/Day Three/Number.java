import java.util.Arrays;
public class Number{
	public static void main(String[] args){
	int [] numbers = { 10 ,20 , 30 , 40 , 50};
	
	int temp ;
	for(int count = 0 ; count < numbers.length /2 ; count++){
		for(int counter = numbers.length -1 - count ; counter > numbers.length /2 ; counter--){
			temp = numbers[count];
			numbers[count] = numbers[counter];
			numbers[counter] = temp;
			break;
		}
	}
	System.out.print(Arrays.toString(numbers));
		}
}
