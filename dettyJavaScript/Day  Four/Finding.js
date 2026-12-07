
function valueFind(numbers , userInput){
	for(let index = 0 ; index < numbers.length ; index++){
		if(numbers[index] == userInput){
			return index;
		}
	}
	return -1;
}



let userInput = Number(prompt("Enter the number you're looking for: "));
let number =[1,2,3,4,6,9];

console.log(valueFind(number , userInput));













