import re

messageToStops = ["t", "n", "tidak", "no"]

print("=" * 99)
print("Hai, selamat datang di welcome")
print("=" * 99)

while True:
    try:
        name = input("Enter your name: ")
        if not re.findall("^[A-Za-z]+$", name):
            raise ValueError("Input nama hanya boleh huruf")
        age = int(input("Enter your age: "))
        income = input("Enter your income: ")
        income = int(income.replace(".", "").replace(",", ""))
    except ValueError as e:
        print("=" * 99)
        print(f"Input error: {e}. Masukkan input yang benar")
        print("=" * 99)
        continue

    MIN_AGE = 21
    MIN_INCOME = 3000000
    MIN_INCOME_TO_ELIGIBLE = 8000000

    status = "Not Eligible"
    if age >= MIN_AGE:
        if income >= MIN_INCOME_TO_ELIGIBLE:
            status = "Eligible"
        elif MIN_INCOME <= income < MIN_INCOME_TO_ELIGIBLE:
            status = "Manual Review"
        else:
            status = "Not Eligible"

    print("=" * 99)
    print(f"Hi {name}, you are {status}")
    print("=" * 99)

    message = input("Apakah mau lanjut (y/t)? ")
    if message.lower() in messageToStops:
        print("Program berhenti")
        break
