/*
 * LeetCode 1357. Apply Discount Every n Orders (Medium)
 * https://leetcode.com/problems/apply-discount-every-n-orders/
 *
 * QUESTION
 * Design a Cashier for a store with a discount interval n, a discount, and
 * product ids with prices. getBill takes the products and amounts a
 * customer buys and returns the total bill, applying the discount to
 * every nth customer.
 *
 * HOW I SOLVED IT (workflow)
 * 1. Read the question: the cashier needs fast price lookups and a count
 *    of customers so far, so store the p product prices in a map and
 *    keep a counter.
 * 2. In the constructor, save n and discount, build a map from product id
 *    to price, and start the customer count at 0.
 * 3. In getBill, add up price * amount for the k products in the bill,
 *    then increase the customer count by 1.
 * 4. If the count is a multiple of n, apply the discount: multiply the
 *    bill by (100 - discount) / 100; otherwise charge the full bill.
 * 5. Checked against the samples, then submitted.
 *
 * Pattern: Hash map lookups
 * Time: O(k) per bill  Space: O(p)
 */

class Cashier {
    private int n;
    private int discount;
    private Map<Integer, Integer> prices;
    private int customerCount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.prices = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            this.prices.put(products[i], prices[i]);
        }
        this.customerCount = 0;
    }
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        for (int i = 0; i < product.length; i++) {
            bill += prices.get(product[i]) * amount[i];
        }
        customerCount++;
        if (customerCount % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }
        return bill;
    }
}
