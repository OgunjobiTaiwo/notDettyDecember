const prompt = require('prompt-sync');

let userInput = 0;
let count = 0;
const store = [];

while (userInput !== 22) {
  userInput = Number(prompt("Enter a number: "));
  if (userInput < 2 || userInput > 14) {
    console.log("invalid  ");
  } else {
    store[count] = userInput;
    count++;
  }
}

for (let counter = 0; counter < store.length; counter++) {
  let line = "";
  for (let symbol = 0; symbol < store[counter]; symbol++) {
    line += "*";
  }
  console.log(line);
}
