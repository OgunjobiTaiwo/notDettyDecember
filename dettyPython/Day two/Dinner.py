def negativeNumber(number):
	negative = 0
	for index in range(len(number)):
		if number[index] < 0:
			negative += 1
	return negative
numbers = [10 , -3 , -7 , 2 , 5]
print("Negative numbers in the array:", negativeNumber(numbers))






