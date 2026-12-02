const prompt = require('prompt-sync')();

  function wage(int delivery){
    let  pay = 0 ;
    if (delivery >= 70){
      pay = delivery * 500 ;
    }
    else if (delivery >= 60){
      pay = delivery * 250;
    }
    else if(delivery >= 50){
      pay = delivery * 200;
    }
    else {
      pay = delivery * 160;
    }
    return pay ;
  }

 
 

  let delivery = prompt(Number("Enter number of delivery : "));
  console.log(wage(delivery));
  }
}

   













	
	
	
