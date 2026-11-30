import java.util.HashMap;

public class LC1357_ApplyDiscount {
}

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
}
