const prompt = require('prompt-sync')();

let number = Number(prompt("Enter number of petals : "));
let digit = Number(prompt("Enter number of petals : "));

function flowerType(number, digit) {
	let petal = true;
	if(number % 2 == 0 && digit % 2 == 1 || number % 2 == 1 && digit % 2 == 0){
	}
	else{
		petal = false;
	}
	return petal;
}
console.log(flowerType(number,digit));
