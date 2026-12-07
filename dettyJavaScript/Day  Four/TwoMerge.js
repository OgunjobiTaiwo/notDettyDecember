
function bubbleSort(numbers){
	for(let count = 0; count < numbers.length -1 ; count++){
		for(let counter = 0 ; counter < numbers.length -1 -count ; counter++){
			if(numbers[counter] > numbers[counter + 1]){
				let temp = numbers[counter];
				numbers[counter] = numbers[counter + 1];
				numbers[counter + 1] = temp ;
			}
		}
	}
}










function merge(numbers , digits){
	let merged = new Array(numbers.length + digits.length);
	
	for(let count = 0 ; count < digits.length ; count++){
		merged[count] = numbers[count];
	}
	for(let counter = 0 ; counter < digitslength ;counter++){
		merged[numbers.length + counter] = digits[counter];
	}
	bubbleSort(merged);
	
	return merged;
	

let number = [24 , 32 ,19 ,20 , 2, 5];
let digit = [25 , 31 ,18 , 21 ,6 , 8];

console.log(merge(number,digits));

