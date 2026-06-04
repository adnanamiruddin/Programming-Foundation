try:
    age = int(input("Enter age: "))
    print(f"Next year: {age + 1}")
except ValueError:
    print("Please enter a valid number")
