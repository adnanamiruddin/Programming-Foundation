from customer_class import Customer
from risk_assessor_class import RiskAssessor

# Creating on instance
customer1 = Customer("Rina", 24, 8_500_000, 9_000_000)
print(customer1.name)
# print(customer1.name)
# print(customer1.age)
# print(customer1.salary)
customer1.show_summary()
# customer1Dbr = customer1.calculate_dbr()
# print(customer1Dbr)

assessor = RiskAssessor()
customer1AssessResult = assessor.assess(customer1)
print(f"{customer1.name} is {assessor.assess(customer1)}")
