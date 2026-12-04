numbers = [1,2,3,4,5,6,7,8,9]
def even_odd (numbers):
    
    
    equivalent = []
    for number in numbers:
        if number % 2 == 0:
              equivalent.append(True)
            
        else:
           
            equivalent.append (False)
            
          
    return equivalent
              	
print(even_odd(numbers))

	

