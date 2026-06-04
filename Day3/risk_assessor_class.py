class RiskAssessor:
    def assess(self, customer):
        decision = ""
        if customer.age < 21:
            decision = "Not Eligible"
        elif customer.salary >= 8_000_000:
            decision = "Eligible"
        elif customer.salart >= 3_000_000:
            decision = "Manual Review"
        else:
            return "Not Eligible"
        return decision
