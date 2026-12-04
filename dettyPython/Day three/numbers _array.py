numbers = [10 , 20 ,30 ,40 ,50]

temp = 0

for count in range(len(numbers //2):
	for counter in range(len(numbers - 1 - count , len(numbers)//2, -1):
		temp = numbers[count]
		numbers[count] = numbers[counter]
		numbers[counter] = temp
		break
print(numbers)







