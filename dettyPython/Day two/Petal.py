def flowerType(number , digit):
    petal = True
    if(number % 2 == 0 and digit % 2 == 1) or (number % 2 == 1 and digit % 2 == 0):
        return petal
    else:
        petal = False
    return petal
number=int(input("Enter number of petals: "))
digit = int(input("Enter number of petals: "))

print("You both are in love\n ", flowerType(number,digit))

   
