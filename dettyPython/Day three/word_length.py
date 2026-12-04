sentence = " I enjoy learning java programming everyday"

wordLength = 0
wordCount = 0

for count in range(len(sentence)):
	if sentence[count] != ' ':
		wordLength += 1
	else:
		if wordLength > 5:
			wordCount += 1
		wordLength = 0
if wordLength > 5:
	wordCount += 1
print("Words longer than 5: "wordCount)




