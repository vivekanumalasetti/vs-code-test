package Arrays;

// public class BuySellStocks {

//     //Method to find the code for stocks buying and selling to get Max profit
//     public static void profit(int stocks[], int len){
//         //Buying the stock at low price
//         int Buy = Integer.MIN_VALUE;
//         for(int i = 0; i<len; i++){
//             Buy = Math.min(stocks[i], stocks[i+1]);
//         }

//         //Selling Stocks at high value
//         int Sell = Integer.MIN_VALUE;
//         for(int i = 0; i<len; i++){
//             Sell = Math.max(stocks[i], stocks[i+1]); 
//         }

//         //Finding the Profit to get the max price
//         int profit = Sell - Buy;

//         System.out.println("Your Max Profit amount by selling is : " + profit);
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int stocks[] = {7,1,5,3,6,4};
//         int len = stocks.length;

//         profit(stocks, len);

//     }
// }


//Correct logic 
public class BuySellStocks {
    
    //Function to find the max profit from selling and buying the stocks
    public static void profit(int stock[], int len){
        int buyStocks = Integer.MAX_VALUE;
        int Maxprofit = 0;

        for(int i=0; i<len; i++){
            if (buyStocks < stock[i]) {
                int profit = stock[i] - buyStocks;
                Maxprofit = Math.max(Maxprofit, profit);
            } else{
                buyStocks = stock[i];
            }
        }

        System.out.print(Maxprofit);
        System.out.println();
    }

    public static void main(String[] args) {
        int stock[] = {7,1,5,3,6,4};
        int len = stock.length;

        System.out.print("The Max profit will be : ");
        profit(stock, len);
    }
}
