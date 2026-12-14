from decimal import Decimal
class Account:

    def __init__(self,name: str):
        self.name = name.lower()
        self.balance = Decimal("0.00")

    def deposit(self,amount: Decimal):
        if amount < Decimal("0.00"):
            raise ValueError("Cannot deposit negative amount")
        self.balance += amount

    def balance(self) -> Decimal:
        return self.balance

    def withdraw(self, amount: Decimal):

        if amount > self.balance:
            raise ValueError("Cannot withdraw negative amount")
         self.balance -= amount

