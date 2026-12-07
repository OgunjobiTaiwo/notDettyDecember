import java.util.Scanner;
import java.util.Arrays;

public class CalculatorMI{



    public static int [] mode(int[] digits){
    
   

    int highest = 1;
    int mode = digits[0];

    for (int position = 0; position < digits.length; position++) {

        int checker = 1;

        for (int index = position + 1; index < digits.length; index++) {

            if (digits[position] == digits[index] ) {
                checker++;
            }
        }

        if (checker > highest) {
            highest = checker;
            mode = digits[position];
        }
    }

    return new int[] {mode};
}
        
          
   
    
    
    
      













public static void main(String[] args){
Scanner input = new Scanner(System.in);
int number;
int  count = 0;
int [] counter = new int[100];


System.out.print("Enter any number(0 to stop): ");
number = input.nextInt();
while (number != 0){

 counter[count] = number ;
 count++;
 
 System.out.print("Enter any number (0 to stop): ");
        number = input.nextInt();

}

int [] digits = new int[count];
      for(int index = 0 ; index < digits.length ; index++){
          digits[index] = counter[index];
        }


int[] result = mode(digits);
System.out.print(Arrays.toString( result));

}



}    
