class Cashier {
    int customer_count;
    int n, discount;
    HashMap<Integer,Integer> hm;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        customer_count=0;
        this.n=n;
        this.discount=discount;

        hm=new HashMap<>();
        for(int i=0;i<products.length;i++){
            hm.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customer_count++;
        double bill=0;
        for(int i=0;i<product.length;i++){
            bill+=(double)hm.get(product[i])*amount[i];
        }
        if(customer_count%n==0){
            bill=bill-(bill*discount/100.0);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */