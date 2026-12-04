
public class Word{
	public static void main(String[] args){
	String sentence = "I enjoy learning java programming everyday";
	
	int wordLength =0;
	int wordCount = 0;
	
	for(int count = 0 ; count < sentence.length(); count++){
	
		if(sentence.charAt(count) != ' '){
			wordLength++;
		}
		else{
			if(wordLength > 5){
			wordCount++;
			}	
			wordLength = 0;
		}
	}
	
	if(wordLength > 5){
		wordCount++;
	}
	System.out.print("Words longer than 5: " + wordCount);
	
	}
	

}
