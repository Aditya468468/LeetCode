class Cashier 
{

    int n;
    int discount;
    Map<Integer,Integer> priceMap;
    int currCustomer;

    public Cashier(int n, int discount, int[] products, int[] prices) 
    {
        this.n=n;
        this.discount=discount;
        this.priceMap=new HashMap<>();
        for(int i=0;i<products.length;i++)
        {
            priceMap.put(products[i],prices[i]);// Now every product is associated with its price tag
        }
        this.currCustomer=0;
    }
    
    public double getBill(int[] product, int[] amount) 
    {
        currCustomer++; // A new customer

        long totalBill=0;
        for(int i=0;i<product.length;i++)
        {
            totalBill+=((long)(amount[i]*priceMap.get(product[i])));
        }
        //Now lets see can he get discount
        if(n==currCustomer)
        {
            currCustomer=0;
            return totalBill*((100.0-discount)/100.0);
           
        }

        return (double)totalBill;

        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */