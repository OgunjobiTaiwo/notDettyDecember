


	function secondlargestElement(number){
	let largest = number[0];
	let second = number[1];
		if(largest < second){
		let temp = largest;
		largest = second;
		second = temp;
		}
	
		for(let index = 2 ; index < number.length ; index++){
		
			
				if (number[index] > largest){
					second = largest;
					largest = number[index];
				}
				else if(number[index] < largest && number[index] > second){
					second = number[index];
				}
			
		}
		return second;
	}
		
	
	function secondlargestElement(number){
	let largest = number[0];
	let second = number[1];
		if(largest < second){
		let  temp = largest;
		largest = second;
		second = temp;
		}
	
		for(let index = 0 ; index < number.length ; index++){
		
			
				if (number[index] > largest){
					second = largest;
					largest = number[index];
				}
				else if(number[index] < largest && number[index] > second){
					second = number[index];
				}
			
		}
		return second;
	}
		
	
	
	
	
	
let numbers = [5 , 7 ,35 , 60 ,15 ];
let digits = [3.2 , 11.7 , 20.0 , 55.8 ,33.2];
console.log("Second largest: " + secondlargestElement(numbers));
console.log("Second largest: " + secondlargestElement(digits));
	







             































































