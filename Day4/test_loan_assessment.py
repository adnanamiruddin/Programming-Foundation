import unittest
from assessment_lib import validate_customer_by_age_and_income


class TestLoanAssessment(unittest.TestCase):
    # Skenario testing yang mau diujikan

    # 1. Test logic Eligible
    def test_customer_eligible(self):
        result = validate_customer_by_age_and_income(25, 9_800_000)
        self.assertEqual(result, "Eligible")

    # 2. Test logic Not Eligible
    def test_customer_not_eligible(self):
        result = validate_customer_by_age_and_income(30, 2_000_000)
        self.assertEqual(result, "Not Eligible")

    # 3. Test logic Manual Review
    def test_customer_manual_review(self):
        result = validate_customer_by_age_and_income(35, 5_600_000)
        self.assertEqual(result, "Manual Review")

    # 4. Test logic Not Eligible by Age
    def test_customer_not_eligible_by_age(self):
        result = validate_customer_by_age_and_income(18, 11_000_000)
        self.assertEqual(result, "Not Eligible")


if __name__ == "__main__":
    unittest.main()
