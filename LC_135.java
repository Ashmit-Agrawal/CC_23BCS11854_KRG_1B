class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int totalCandies = n;
        int i = 1;
        while (i < n) {
            if (ratings[i] == ratings[i - 1]) {
                i++;
                continue;
            }
            int p = 0;
            while (i < n && ratings[i] > ratings[i - 1]) {
                p++;
                totalCandies += p;
                i++;
            }
            if (i == n) {
                return totalCandies;
            }
            int curr = 0;
            while (i < n && ratings[i] < ratings[i - 1]) {
                curr++;
                totalCandies += curr;
                i++;
            }
            totalCandies -= Math.min(p, curr);
        }
        return totalCandies;        
    }
}
