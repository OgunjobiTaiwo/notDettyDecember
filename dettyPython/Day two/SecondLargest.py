
def secondLargestInteger(number):
	largest = number[0]
	second = number[1]
	
	if largest < second :
		temp = largest
		largest = second
		second = temp
	for index in range(2 , len(number)):
		if number[index] > largest:
			second = largest 
			largest = number[index]
		elif number[index] < largest and number[index] > second :
			second = number[index]
	return second
	
def secondLargestDouble(number):
	largest = number[0]
	second = number[1]
	
	if largest < second :
		temp = largest
		largest = second
		second = temp
	for index in range(2 , len(number)):
		if number[index] > largest:
			second = largest 
			largest = number[index]
		elif number[index] < largest and number[index] > second :
			second = number[index]
	return second



numbers =[5,7,35,60,15]
digits = [3.2 ,11.7,20.0,55.8,33.2]

print("Second largest:", secondLargestInteger(numbers))
print("Second largest:", secondLargestDouble(numbers))




