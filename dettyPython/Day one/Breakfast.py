def upper(text):
result = ""

small ="abcdefghijklmnopqrstuvwxyz"
upper ="ABCDEFGHIJKLMNOPQRSTUVWXYZ"

for letter in text:
    if letter in small:
        result+=upper[small.index(letter)]
    else:
    result+=letter

         
    return result

text = input("Enter a word: ")
print(upper(text))
