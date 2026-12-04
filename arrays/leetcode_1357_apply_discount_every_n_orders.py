"""
LeetCode 1357. Apply Discount Every n Orders (Medium)
https://leetcode.com/problems/apply-discount-every-n-orders/

QUESTION
Design a Cashier for a store with a discount interval n, a discount, and
product ids with prices. getBill takes the products and amounts a
customer buys and returns the total bill, applying the discount to
every nth customer.

HOW I SOLVED IT (workflow)
1. Read the question: the cashier needs fast price lookups and a count
   of customers so far, so store the p product prices in a map and
   keep a counter.
2. In the constructor, save n and discount, build a map from product id
   to price, and start the customer count at 0.
3. In getBill, add up price * amount for the k products in the bill,
   then increase the customer count by 1.
4. If the count is a multiple of n, apply the discount: multiply the
   bill by (100 - discount) / 100; otherwise charge the full bill.
5. Checked against the samples, then submitted.

Pattern: Hash map lookups
Time: O(k) per bill  Space: O(p)
"""


class Cashier:
    def __init__(self, n: int, discount: int, products: list[int], prices: list[int]):
        self.n = n
        self.discount = discount
        self.prices = dict(zip(products, prices))
        self.customer_count = 0

    def getBill(self, product: list[int], amount: list[int]) -> float:
        bill = 0.0
        for i in range(len(product)):
            bill += self.prices[product[i]] * amount[i]
        self.customer_count += 1
        if self.customer_count % self.n == 0:
            bill = bill * (100 - self.discount) / 100.0
        return bill
