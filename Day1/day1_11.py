messageToStops = ["t", "n", "tidak", "no"]

print("=" * 99)
print("Hai, selamat datang di welcome")
print("=" * 99)


while True:
    name = input("Enter your name: ")
    age = int(input("Enter your age: "))
    income = input("Enter your income: ")
    income = int(income.replace(".", "").replace(",", ""))

    MIN_AGE = 21
    MIN_INCOME = 3000000

    isEligible = False
    if age >= MIN_AGE and income >= MIN_INCOME:
        isEligible = True

    print("=" * 99)
    (
        print(f"Hi {name}, you are eligible")
        if isEligible
        else print(f"Hi {name}, sorry you are not eligible")
    )
    print("=" * 99)

    message = input("Apakah mau lanjut (y/t)? ")
    if message.lower() in messageToStops:
        print("Program berhenti")
        break
