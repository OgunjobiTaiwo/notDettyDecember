let numbers = [10 ,20 ,30 ,40 ,50];
let temp;

for(let count = 0 ; count < numbers.length / 2; count++){
	for(let counter = numbers.length -1 - count ; counter > numbers.length / 2; counter--){
		temp = numbers[count];
		numbers[count] = numbers[counter];
		numbers[counter] = temp;
		
		break;
	}
}
console.log(numbers);






