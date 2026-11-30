class Cashier {

    int n;
    int discount;
    Map<Integer, Integer> map = new HashMap<>();
    int customerNumber = 0;

    //constructor given
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for(int i = 0; i<products.length; i++){
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customerNumber++;
        double bill = 0;

        for(int i = 0; i<product.length; i++){
            int price = map.get(product[i]);

            bill = bill + price * amount[i];
        }

        //check if this is the nth customer 
        if(customerNumber == n) {
            // reset the customerNumber 
            customerNumber  = 0;

            // decreases the discount value
            bill = bill * ((100 - discount) / 100.0);
        }

        return bill ;
    }
}//solved

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */