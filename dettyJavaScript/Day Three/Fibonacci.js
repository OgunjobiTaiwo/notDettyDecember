
let first = 0;
let second = 1;
let sum = 0;

console.log(first);
console.log(second);

for(let count = 0 ; first + second <= 100 ; count++){
	sum = first + second ;
	if(sum > 100){
	break;
	}
	console.log(sum);
	
	first = second;
	second = sum;
}



