import java.util.Scanner;
public class Logistics{
  public static int wage(int delivery){
    int pay = 0 ;
    if (delivery >= 70){
      pay = delivery * 500 ;
    }
    else if (delivery >= 60){
      pay = delivery * 250;
    }
    else if(delivery >= 50){
      pay = delivery * 200;
    }
    else {
      pay = delivery * 160;
    }
    return pay ;
  }

  public static void main(String[] args){
  Scanner input = new Scanner(System.in);
  System.out.print("Enter number of delivery : ");
  int delivery = input.nextInt();
  System.out.print(wage(delivery));
  }
}

   













	
	
	
