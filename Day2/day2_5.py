from assessment_lib import (
    input_customer_data,
    validate_customer_by_age_and_income,
    print_customer_result,
    print_decoration,
    is_not_continue,
)

print_decoration()
print("Hai, selamat datang di welcome")
print_decoration()

while True:
    try:
        name, age, income = input_customer_data()
        status = validate_customer_by_age_and_income(age, income)

        print_customer_result(name, status)
        if is_not_continue():
            print("Program berhenti")
            break

    except ValueError as e:
        print_decoration()
        print(f"Input error: {e}. Masukkan input yang benar!")
        print_decoration()
