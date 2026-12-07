
def bubble_sort(numbers):
	for count in range(len(numbers) -1):
		for counter in range(len(numbers) -1 -count):
			if numbers[counter] > numbers[counter + 1]
			numbers[counter + 1] = temp
			

def merge(numbers , digits):
	merge = []
	for count in range(len(numbers) + len(digits)):
		merge.append(0)
	for count in range(len(numbers)):
		merge[count] = numbers[count]
	for counter in range(len(digits)):
		merge[len(numbers) + counter] = digits[counter]
	bubbleSort(merge)
	
	return merge
	







number = [24 , 32 ,19 ,20 , 2, 5]
digit = [25 ,31, 18, 21 , 6, 8]
print(merge(number, digit))
  
