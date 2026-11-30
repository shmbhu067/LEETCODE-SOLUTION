class Cashier {
    private int n;
    private double discountMultiplier;
    private int count;
    private int[] priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountMultiplier = (100.0 - discount) / 100.0;
        this.count = 0;
        this.priceMap = new int[201]; // 1 <= products[i] <= 200
        
        for (int i = 0; i < products.length; i++) {
            priceMap[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0.0;
        
        for (int i = 0; i < product.length; i++) {
            total += priceMap[product[i]] * amount[i];
        }
        
        if (count % n == 0) {
            total *= discountMultiplier;
        }
        
        return total;
    }
}