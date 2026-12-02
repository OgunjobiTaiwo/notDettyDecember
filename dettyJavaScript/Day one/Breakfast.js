function upper(text) {
    let result = "";

    let small = ['a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'];

    let upper = ['A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'];

    for (let index = 0; index < text.length; index++) {

        let current = text[index];

        if (current >= 'a' && current <= 'z') {

            for (let count = 0; count < small.length; count++) {

                if (current === small[count]) {
                    result = result + upper[count];
                    break;
                }
            }

        } else {
            result = result + current;
        }
    }

    return result;
}


let text = prompt("Enter a word:");

console.log(upper(text));
