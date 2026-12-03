
number = int(input("Enter a number: "))
counter = 0

for count in range(1, number+1):
    if number % count == 0:
        counter+=1
if counter == 2:
    for digit in range(2 , number + 1):
        increase = 0
        for prime in range(1, digit + 1):
            if digit % prime == 0:
                increase+=1
        if increase == 2:
            print(digit,end=" ")
else:
    print("Not a prime number")








 

