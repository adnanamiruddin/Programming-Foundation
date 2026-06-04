import sys
from assessment_lib import (
    validate_customer_by_age_and_income,
    print_decoration,
    get_customer_data_from_csv,
    display_customers_result,
)

if len(sys.argv) < 2:
    print(f"Usage: Python {sys.argv[0]} <filename>")
else:
    filename = sys.argv[1]
    customer_data = get_customer_data_from_csv(filename)

    if len(customer_data) == 0:
        exit

    print_decoration()
    print("Hai, selamat datang di welcome Python")
    print_decoration()

    for customer in customer_data:
        status = validate_customer_by_age_and_income(
            customer["age"], customer["salary"]
        )
        display_customers_result(customer["name"], status)

# customers = []
# for row in file_content.splitlines()[1:]:
#     name, age, salary = row.split(",")
#     customer = {"name": name, "age": int(age), "salary": int(salary)}
#     customers.append(customer)
