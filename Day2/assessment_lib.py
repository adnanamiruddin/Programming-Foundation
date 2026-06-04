import re
import csv


def input_customer_data():
    name = input("Enter your name: ")
    if not re.findall("^[A-Za-z ]+$", name):
        raise ValueError("Input nama hanya boleh huruf")
    age = int(input("Enter your age: "))
    income = input("Enter your income: ")
    income = int(income.replace(".", "").replace(",", ""))
    return name, age, income


def validate_customer_by_age_and_income(age, income):
    MIN_AGE = 21
    MIN_INCOME = 3000000
    MIN_INCOME_TO_ELIGIBLE = 8000000

    status = "Not Eligible"
    if age >= MIN_AGE:
        if income >= MIN_INCOME_TO_ELIGIBLE:
            status = "Eligible"
        elif MIN_INCOME <= income < MIN_INCOME_TO_ELIGIBLE:
            status = "Manual Review"
    return status


def print_customer_result(name, status):
    print_decoration()
    print(f"Hi {name}, you are {status}")
    print_decoration()


def is_not_continue():
    message_to_stops = ["t", "n", "tidak", "no"]
    message = input("Apakah mau lanjut (y/t)? ")
    if message.lower() in message_to_stops:
        return True
    return False


def get_customer_data_from_csv(filename):
    try:
        customers_data = []
        with open(filename, "r") as file:
            reader = csv.DictReader(file)
            for row in reader:
                # print(row)
                customer = {
                    "name": row["name"],
                    "age": int(row["age"]),
                    "salary": float(row["salary"]),
                }
                customers_data.append(customer)
        return customers_data
    except FileNotFoundError:
        print(f"File not found: {filename}")


def display_customers_result(name, status):
    print(f"Name: {name} -> {status}")


def print_decoration():
    print("=" * 99)
