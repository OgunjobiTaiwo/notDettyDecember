let numbers = [10, -5, 6, -2, -7, 4];
function negativeNumber(number){
	let negative = 0;
	
	for(let index = 0; index < number.length ; index++){
		if (number[index] < 0){
			negative ++;
		}
	}
	return negative;
}

console.log("Negative numbers in the array: " , negativeNumber(numbers));

