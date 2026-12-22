class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {

        int total = numBottles;

        //after drinking, all the bottles become empty
        int empty = numBottles;

        while(empty >= numExchange){

            //calculate how many bottles we can get by exchanging empty bottles
            int newBottles = empty / numExchange;

            total = total + newBottles;

            //calculate remaining empty bottles that were not exchanged
            int remaining = empty % numExchange;

            empty = remaining + newBottles;
        }

        return total;
        
    }
}