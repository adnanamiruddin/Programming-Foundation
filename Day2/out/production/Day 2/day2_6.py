import csv
from assessment_lib import (
    validate_customer_by_age_and_income,
    print_decoration,
    get_customers_data_from_csv,
)

print_decoration()
print("Hai, selamat datang di welcome")
print_decoration()

customers_data = get_customers_data_from_csv("customers.csv")

for customer in customers_data:
    status = validate_customer_by_age_and_income(customer["age"], customer["salary"])
    print(f'Name: {customer["name"]} -> {status}')

# customers = []
# for row in file_content.splitlines()[1:]:
#     name, age, salary = row.split(",")
#     customer = {"name": name, "age": int(age), "salary": int(salary)}
#     customers.append(customer)
