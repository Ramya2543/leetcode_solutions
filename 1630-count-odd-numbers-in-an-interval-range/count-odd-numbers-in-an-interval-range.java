class Solution {
    public int countOdds(int low, int high) {
        int count = (high-low)/2;
        //this high - low gives how many numbers are there including low and high
        // we want only odd numbers so we do /2
        //this is ok if low and high are bth even
        if(low%2!=0 || high%2!=0) // if any one is odd we want to do  extra count+1 
        {
            count++;
        }
        return count;
    }
}