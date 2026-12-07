import java.util.Arrays;
public class Together{
  
  public static String[] separateWords(String userSentence){
  char[] sentenceCharacters = new char[userSentence.length()];
  
  int checker = 0;
  
      for(int count = 0 ; count < userSentence.length(); count++){
          sentenceCharacters[count] = userSentence.charAt(count);
      }
        
        String[] extractedWords = new String[4];
        String currentWord ="";
        
        
        for(int count = 0; count < sentenceCharacters.length; count++){
        
                if(sentenceCharacters[count] != ' '){
                currentWord += sentenceCharacters[count];
               
                }
            
               if (sentenceCharacters[count] == ' ' || count == sentenceCharacters.length -1) {
                   extractedWords[checker] = currentWord; 
                   currentWord="";
                   checker++;
                 } 
           
           }
           return extractedWords;
            
            
}


public static void main(String[] args){

String sentence = ("I love programming alot");
System.out.print(Arrays.toString(separateWords(sentence)));



}


}

















