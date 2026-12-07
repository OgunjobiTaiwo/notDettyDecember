import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;


public class CalculatorMITest {
@Test
public void testTheHighestOccurencingNumber(){

// given
int [] numbers = {1 , 2 ,2 ,5, 6} ;
int [] digits = new int [numbers .length];
for (int index = 0; index < numbers.length; index++) {
    digits[index] = numbers[index];
}

// when

int [] result = CalculatorMI.mode( digits);

// check
assertArrayEquals(new int [] {2} , result);
}
}
