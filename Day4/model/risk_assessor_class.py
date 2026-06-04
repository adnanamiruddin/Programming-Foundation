class RiskAssessor:
    def assess(self, customer):
        MIN_AGE = 21
        MIN_INCOME = 3000000
        MIN_INCOME_TO_ELIGIBLE = 8000000

        status = "Not Eligible"
        if customer.age >= MIN_AGE:
            if customer.salary >= MIN_INCOME_TO_ELIGIBLE:
                status = "Eligible"
            elif MIN_INCOME <= customer.salary < MIN_INCOME_TO_ELIGIBLE:
                status = "Manual Review"

        if customer.age == -1 or customer.salary == -1:
            status = "***Error Line"

        return status
