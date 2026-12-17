   
    
    public class ChristmasSong{
    
    
   public static void  lyric(int value){
	
	
	 String [] lyrics = {
	"Twelve drummers drumming",
	"Eleven pipers piping",
	"Ten lords a-leaping",
	"Nine ladies dancing",
	"Eight maids a-milking",
	"Seven swans a-swimming",
	"Six geese a-laying",
	"Five golden rings",
	"Four calling birds",
	"Three french hens",
	"Two turtle doves and",
	"A partridge in a pear tree"
	
 	 };

		for(int counter = 1; counter == 1 ; counter++){
			
			for(int count = 12 - value ; count < 12 ; count++){

				System.out.println(lyrics[count] );
				
			}
				
		} 
		
	}
	
	public static void day(int value){
  
  switch (value){
      case 1:
     
         System.out.print("On the First day of christmas my true love sent to me\n");
         break;
      case 2:
         System.out.print("On the Second day of christmas my true love sent to me\n");
         break;
      case 3:
        System.out.print("On the Third day of christmas my true love sent to me\n");
        break;
      case 4:
         System.out.print("On the fourth day of christmas my true love sent to me\n");
         break;
      case 5:
         System.out.print("On the Fifth day of christmas my true love sent to me\n");
         break;
      case 6 :
        System.out.print("On the Sixth day of christmas my true love sent to me\n");
        break;
      case 7 :
        System.out.print("On the seventh day of christmas my true love sent to me\n");
        break;
      case 8 :
        System.out.print("On the eight day of christmas my true love sent to me\n");
        break;
      case 9 :
        System.out.print("On the ninth day  christmas my true love sent to me\n");
        break;
      case 10 :
        System.out.print("On the tenth day of christmas my true love sent to me\n");
        break;
      case 11 :
         System.out.print("On the Eleventh day of christmas my true love sent to me\n");
         break;
      case 12 :
        System.out.print("On the Twelfth day of christmas my true love sent to me\n");
        break;
      }
  
 
}
    


	public static void main(String[] args){
  
  for(int value = 1 ; value <= 12 ; value++){
  
          day(value);
          lyric(value);
          System.out.println();
        
  }
  




  }
}
	

