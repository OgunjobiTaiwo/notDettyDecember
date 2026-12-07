

print("""
Pizza type       Number of Slices    Price per box
1. Sapa Size     4                   2,500
2. Small Money   6                   2,900
3. Big boys      8                   4,000
4. Odogwu        12                  5,200
""")

userInput = int(input("Enter the number of guests: "))
userChoice = int(input("Make a choice between 1 to 4: "))

match userChoice:

    case 1:

        sapaSize = userInput // 4

        if userInput % 4 != 0:
            sapaSize += 1

        print("Number of boxes of pizza to buy:", sapaSize)

        totalSapaSlice = 4 * sapaSize
        leftOverSlice = totalSapaSlice - userInput

        print("Number of slices left:", leftOverSlice)

        totalPrice = sapaSize * 2500
        print("Total price:", totalPrice)


    case 2:

        smallMoney = userInput // 6

        if userInput % 6 != 0:
            smallMoney += 1

        print("Number of boxes of pizza to buy:", smallMoney)

        totalSmallSlice = 6 * smallMoney
        leftSmallSlice = totalSmallSlice - userInput

        print("Number of slices left:", leftSmallSlice)

        totalMoney = smallMoney * 2900
        print("Total price:", totalMoney)


    case 3:

        bigBoys = userInput // 8

        if userInput % 8 != 0:
            bigBoys += 1

        print("Number of boxes of pizza to buy:", bigBoys)

        totalBigSlice = 8 * bigBoys
        leftBigSlice = totalBigSlice - userInput

        print("Number of slices left:", leftBigSlice)

        totalBoys = bigBoys * 4000
        print("Total price:", totalBoys)


    case 4:

        odogwu = userInput // 12

        if userInput % 12 != 0:
            odogwu += 1

        print("Number of boxes of pizza to buy:", odogwu)

        totalOdogwuSlice = 12 * odogwu
        leftOdogwuSlice = totalOdogwuSlice - userInput

        print("Number of slices left:", leftOdogwuSlice)

        totalOdogwu = odogwu * 5200
        print("Total price:", totalOdogwu)


    case _:
        print("Invalid choice")

