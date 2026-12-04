
let sentence = "I enjoy learning java programming everyday";

let wordLength = 0;
let wordCount = 0;

for(let count = 0 ; count < sentence.length ; count++){
	if(sentence.charAt(count) != ' '){
		wordLength++
	}
	else{
		if(wordLength > 5){
			wordCount++;
		}
		wordLength = 0;
}
if(wordLength > 5){
	wordCount++
}
console.log("Words longer than 5: " + wordCount);


