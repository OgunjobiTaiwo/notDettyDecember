def wage(delivery):
    pay = 0
    if delivery >= 70:
        pay = delivery * 500
    elif delivery >= 60:
        pay = delivery * 250
    elif delivery >= 50:
        pay = delivery * 200
    else:
        pay = delivery * 160
    return pay
delivery = 64
print(wage(delivery))
