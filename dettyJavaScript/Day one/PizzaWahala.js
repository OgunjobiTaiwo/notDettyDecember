

console.log(`

Pizza type	Number of Slices	Price per box
1.Sapa size     4                       2,500
2.Small Money   6                       2,900
3.Big boys      8                       4,000
4.Odogwu        12                      5,200
`)

let userInput = Number(prompt("Enter the number of guests: "));
let UserChoice = Number(prompt("Make a choice between 1 to 4: "));

switch(userChoice){
	case 1:
	let sapaSize = Math.floor(userInput / 4);
	if(userInput % 4 != 0){
		sapaSize++;
	}
	console.log("Number of boxes of pizza to buy: " + sapaSize);
	let totslSapaSlice = 4* sapaSize;
	let leftOverSlice = totalSapaSlice - userInput;
	
	console.log("Number of slices left: " + leftOverSlice);
	
	let totalPrice = sapaSize * 2500;
	console.log("Total price " + totalPrice);
	
	break;
	


    case 2:

        let smallMoney = Math.floor(userInput / 6);

        if (userInput % 6 != 0) {
            smallMoney++;
        }

        console.log("Number of boxes of pizza to buy: " + smallMoney);

        let totalSmallSlice = 6 * smallMoney;
        let leftSmallSlice = totalSmallSlice - userInput;

        console.log("Number of slices left: " + leftSmallSlice);

        let totalMoney = smallMoney * 2900;
        console.log("Total price: " + totalMoney);

        break;


    case 3:

        let bigBoys = Math.floor(userInput / 8);

        if (userInput % 8 != 0) {
            bigBoys++;
        }

        console.log("Number of boxes of pizza to buy: " + bigBoys);

        let totalBigSlice = 8 * bigBoys;
        let leftBigSlice = totalBigSlice - userInput;

        console.log("Number of slices left: " + leftBigSlice);

        let totalBoys = bigBoys * 4000;
        console.log("Total price: " + totalBoys);

        break;


    case 4:

        let odogwu = Math.floor(userInput / 12);

        if (userInput % 12 != 0) {
            odogwu++;
        }

        console.log("Number of boxes of pizza to buy: " + odogwu);

        let totalOdogwuSlice = 12 * odogwu;
        let leftOdogwuSlice = totalOdogwuSlice - userInput;

        console.log("Number of slices left: " + leftOdogwuSlice);

        let totalOdogwu = odogwu * 5200;
        console.log("Total price: " + totalOdogwu);

        break;


    default:
        console.log("Invalid choice");
}

