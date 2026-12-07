
let name = "taiwo";
for(let count = 0 ; count <= name.length -1 ; count++){
	let letter = name.charAt(count);
	
	if(count % 2 == 0){
		console.log(letter);
	}
	else{
		continue;
	}
}
console.log("Are at even index");





