print("""
        ATM MENU
1. Deposit
2. Withdraw
3. Check balance
99. Exit
""")

userInput = int(input("Choose number between 1 to 3 (99 to exit): "))

amount = 0
value = 0
balance = 1000

while userInput != 99:

    match userInput:

        case 1:
            amount = int(input("Enter amount to be deposited: "))
            balance = balance + amount
            print(balance, "total balance after", amount, "deposit")

        case 2:
            value = int(input("Enter amount to be withdrawn: "))

            if value > balance:
                print("Insufficient funds. This is the amount in your account:", balance)

            else:
                balance = balance - value
                print("Withdrawal Successful!")
                print("Remaining balance", balance)

        case 3:
            print("Current balance is:", balance)

        case _:
            print("Invalid option. Please choose 1, 2, 3 or 99.")

    userInput = int(input("\nChoose another option (99 to exit): "))

print("Thank you for using our ATM!")

