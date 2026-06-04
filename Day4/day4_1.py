import sys
from assessment_lib import (
    # validate_customer_by_age_and_income,
    print_decoration,
    get_customer_data_from_csv,
    display_customers_result,
    print_summary,
    update_summary,
)
from model.risk_assessor_class import RiskAssessor

if len(sys.argv) < 2:
    print(f"Usage: Python {sys.argv[0]} <filename>")
else:
    filename = sys.argv[1]
    customer_data = get_customer_data_from_csv(filename)

    if not customer_data:
        exit

    summary = {"Eligible": 0, "Not Eligible": 0, "Manual Review": 0, "***Error": 0}

    print_decoration()
    print("Hai, selamat datang di welcome Python")
    print_decoration()

    for customer in customer_data:
        # status = validate_customer_by_age_and_income(customer.age, customer.salary)
        assessor = RiskAssessor()
        decision = assessor.assess(customer)
        display_customers_result(customer.name, decision)
        update_summary(summary, decision)

    print_summary(summary)

# customers = []
# for row in file_content.splitlines()[1:]:
#     name, age, salary = row.split(",")
#     customer = {"name": name, "age": int(age), "salary": int(salary)}
#     customers.append(customer)
