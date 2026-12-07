def valueFind(numbers , userInput):
	for index in range(len(numbers)):
		if numbers[index] == userInput:
			return index
	return -1
	
userInput = int(input("Enter the number youre looking for: "))
number = [1, 2, 3, 4, 6, 9]
print(valueFind(number , userInput))













        
