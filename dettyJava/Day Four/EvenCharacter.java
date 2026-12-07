public class EvenCharacter{
	public static void main(String[] args){
	String name = "taiwo";
  for(int count = 0 ; count <= name.length() - 1 ;  count++){
	
	char letter = name.charAt(count);
	if (count % 2 == 0){
	System.out.println(letter);
	
	}
	else{
	continue;
	}
	
  }
	System.out.println("Are at even index");
	}













}

