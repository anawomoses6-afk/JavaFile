import unittest
from  decimal import Decimal
from account import Account


class TestAccount(unittest.TestCase):
    def setup(self):
        self.account = Account("moses",)

    def test_that_account_exist(self):
        self.assertEqual(self.account.name,  "moses")

    def test_account_balance_is_zero(self):
        self.account = Account("moses")
        self.assertEqual(self.account.balance, Decimal("0.00"))

    def test_that_account_can_deposit_(self):
        self.account = Account("moses")
        self.assertEqual(self.account.balance, Decimal("0.00"))
        self.account.deposit(Decimal("5000.00"))
        self.assertEqual(self.account.balance, Decimal("5000.00"))

    def test_that_account_can_not_deposit_negative_amount(self):
        self.account = Account("moses")

        self.assertEqual(self.account.balance, Decimal("0.00"))
        self.assertRaises(ValueError, self.account.deposit(Decimal("-5000.00"))

    def test_that_account_can_withdraw_(self):
        self.account = Account("Moses")
        self.assertEqual(self.account.balance, Decimal("5000.00"))
        self.account.withdraw(Decimal("500.00"))
        self.assertEqual(self.account.balance, Decimal("500.00"))









