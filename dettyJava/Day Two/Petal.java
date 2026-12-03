import java.util.Scanner;
public class Petal{

public static boolean flowerType(int number , int digit){
	boolean petal = true ;
	if (number % 2 == 0 && digit % 2 == 1 || number % 2 == 1 && digit % 2 == 0){
	}
	else{
	petal = false;
	}
return petal ;
	}



public static void main(String[] args){
Scanner input = new Scanner(System.in);
System.out.print("Enter number of petals : ");
int number = input.nextInt();
System.out.print("Enter number of petals : ");
int digit = input.nextInt();


System.out.print("You both are in love\n" + flowerType(number , digit));
}
}
