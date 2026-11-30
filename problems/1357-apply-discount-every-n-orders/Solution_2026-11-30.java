/*
 * Problem: 1357. Apply Discount Every n Orders
 * Link: https://leetcode.com/problems/apply-discount-every-n-orders/
 * Language: java
 * Status: Accepted
 * Runtime: 126 ms (beats 42.70%)
 * Memory: 85.5 MB (beats 82.02%)
 * Date: 2026-11-30 18:14:39
 */

class Cashier {
    private final int n;
    private final int discount;
    private final int[] priceMap;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.priceMap = new int[201]; // Constraints: 1 <= products[i] <= 200
        this.customerCount = 0;

        for (int i = 0; i < products.length; i++) {
            priceMap[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += priceMap[product[i]] * amount[i];
        }

        if (customerCount % n == 0) {
            total *= (100 - discount) / 100.0;
        }

        return total;
    }
}