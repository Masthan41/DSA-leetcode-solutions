/*
LeetCode 1357 - Apply Discount Every n Customers
Approach: Use a HashMap to store the product prices and a counter to track the number of customers. Apply the discount when the counter reaches n.
Time Complexity: O(m) where m is the number of products in the bill
Space Complexity: O(p) where p is the number of products
*/

import java.util.HashMap;

//this is just a placeholder class to make the file compile, the actual implementation is below
public class LC1357_ApplyDiscount {
}

// this is the actual implementation of the Cashier class
class Cashier {
    int n;
    int discount;
    int count = 0;
    HashMap<Integer, Integer> map = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0;
        for (int i = 0; i < product.length; i++) {
            bill += map.get(product[i]) * amount[i];
        }
        if (count == n) {
            bill = bill * ((100 - discount) / 100.0);
            count = 0;
        }
        return bill;
    }

    public static void main(String[] args) {
        int n = 3;
        int discount = 20;
        int[] products = { 1, 2, 3, 4 };
        int[] prices = { 100, 200, 300, 400 };

        Cashier cashier = new Cashier(n, discount, products, prices);

        int[] product1 = { 1, 2 };
        int[] amount1 = { 1, 2 };
        System.out.println("Bill for customer 1: " + cashier.getBill(product1, amount1));

        int[] product2 = { 3 };
        int[] amount2 = { 1 };
        System.out.println("Bill for customer 2: " + cashier.getBill(product2, amount2));

        int[] product3 = { 4 };
        int[] amount3 = { 1 };
        System.out.println("Bill for customer 3: " + cashier.getBill(product3, amount3));
    }
}
