class Customer:
    def __init__(self, name, age, salary, existing_loan=None):
        self.name = name
        self.age = age
        self.salary = salary
        self.existing_loan = existing_loan

    def show_summary(self):
        print("=== Data Customer ===")
        print(f"Customer: {self.name}")
        print(f"Age: {self.age}")
        print(f"Salary: {self.salary}")
        print(f"Existing Loan: {self.existing_loan}")
        print(f"DBR: {self.calculate_dbr():.2f}%")

    def calculate_dbr(self):
        # Debt Burden Ratio
        dbr = (self.existing_loan / self.salary) * 100
        return dbr
