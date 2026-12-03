const prompt = require('prompt-sync')();
let number = Number(prompt("Enter a number: "));

let counter = 0;

for(let count = 1 ; count <= number ; count++){
	if(number % count === 0){
		counter++;
	}
}
if( counter === 2){
	for(let digit = 2 ; digit <= number ; digit++){
		let increase = 0 ;
		for(let prime = 1; prime <= digit ; prime++){
			if(digit % prime === 0){
			increase++;
			}
		}
		if(increase === 2){
			console.log(digit);
		}
	}
}
else{
	console.log("Not a prime number");
}



