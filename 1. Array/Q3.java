public class Q3 {
    public static int buyAndSellStocks(int prices[]){

        int maxProfit=0;
        int buyPrice=prices[0];
        for(int i=1;i<prices.length;i++){
            if(prices[i]>buyPrice){
                int profit=(prices[i]-buyPrice);
                maxProfit=Math.max(profit,maxProfit);
            }
            else{
                buyPrice=prices[i];
            }
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        int prices[]={7,6,4,3,1};
        System.out.println(buyAndSellStocks(prices));

    }
}
