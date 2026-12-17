
def lyric(value):

    lyrics = [
        "Twelve drummers drumming",
        "Eleven pipers piping",
        "Ten lords a-leaping",
        "Nine ladies dancing",
        "Eight maids a-milking",
        "Seven swans a-swimming",
        "Six geese a-laying",
        "Five golden rings",
        "Four calling birds",
        "Three french hens",
        "Two turtle doves and",
        "A partridge in a pear tree"
    ]

    for counter in range(1, 2):

        for count in range(12 - value, 12):

            print(lyrics[count])


def day(value):

    match value:

        case 1:
            print("On the First day of christmas my true love sent to me")

        case 2:
            print("On the Second day of christmas my true love sent to me")

        case 3:
            print("On the Third day of christmas my true love sent to me")

        case 4:
            print("On the Fourth day of christmas my true love sent to me")

        case 5:
            print("On the Fifth day of christmas my true love sent to me")

        case 6:
            print("On the Sixth day of christmas my true love sent to me")

        case 7:
            print("On the Seventh day of christmas my true love sent to me")

        case 8:
            print("On the Eighth day of christmas my true love sent to me")

        case 9:
            print("On the Ninth day of christmas my true love sent to me")

        case 10:
            print("On the Tenth day of christmas my true love sent to me")

        case 11:
            print("On the Eleventh day of christmas my true love sent to me")

        case 12:
            print("On the Twelfth day of christmas my true love sent to me")




for value in range(1, 13):

    day(value)
    lyric(value)

    print()

