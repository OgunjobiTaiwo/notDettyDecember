user_input = 0
count = 0
store = []

while user_input != 22:
    user_input = int(input("Enter a number: "))
    if user_input < 2 or user_input > 14:
        print("invalid  ")
    else:
        store[count](user_input)
        count += 1

for counter in range(len(store)):
    for symbol in range(store[counter]):
        print("*", end="")
    print()
