package easy.leetcode.java;

public class LeetCode121 {
	
	
	public static void main(String[] args) {
	int	[] prices = {7, 1, 5, 3,9, 6, 4};
	
	System.out.println(maxProfit(prices));
	System.out.println(maxProfitTwo(prices));
	}
	
	   
	
	    public static int maxProfit(int[] prices) {
	        int minPrice = Integer.MAX_VALUE;
	        int maxProfit = 0;

	        for (int price : prices) {
	            if (price < minPrice) {
	                minPrice = price; // update min if lower price found
	            } else if (price - minPrice > maxProfit) {
	                maxProfit = price - minPrice; // update max profit if larger gap found
	            }
	        }

	        return maxProfit;
	    }
	    
	    public static int maxProfitTwo(int [] prices) {
	    	int n=prices.length;
	    	int [] maxProfit=new int[n];
	    	
	    	maxProfit[n-1]=prices[n-1];
	    	
	    	for(int i=n-2;i>=0;i--) {
	    		maxProfit[i]=Math.max(prices[i], maxProfit[i+1]);
	    	}
	    	
	    	int ans=0;
	    	
	    	for(int i=0;i<n;i++) {
	    		ans=Integer.max(ans, maxProfit[i]-prices[i]);
	    	}
	    	return ans;
	    }
	}



