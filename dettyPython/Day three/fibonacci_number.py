first = 0
second = 1
sum = 0

print(first)
print(second)

while first + second <= 100:
	sum = first + second
	if sum > 100:
		break
	print(sum)
	first = second
	second = sum




