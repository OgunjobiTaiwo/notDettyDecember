import java.util.Scanner;
public class Breakfast{

public static String upper(String text){

String result = "";
char[]small = {'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
char[]upper = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};

for(int index = 0 ; index < text.length(); index++){
char current = text.charAt(index);
if (current >= 'a' && current <= 'z'){

for(int count = 0 ; count < small.length ; count++){
if(current == small[count]){
result = result + upper[count];
break;
}
}
}else{
result = result + current;
}
}
return result;
}

public static void main(String[] args){
Scanner input = new Scanner(System.in);
System.out.print("Enter a word : ");
String text = input.nextLine();

System.out.println(upper(text));
}
}
