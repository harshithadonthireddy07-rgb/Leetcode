class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time = 0;

        while (true) {
            int adults = Math.min(numAdults, 4);
            int children = Math.min(numChildren + 1, 8);

            int remaining = 12 - adults - children;

            adults += Math.min(numAdults - adults, remaining);
            remaining = 12 - adults - children;

            children += Math.min(numChildren + 1 - children, remaining);

            numAdults -= adults;
            numChildren -= children;

            if (numChildren < 0) {
                return time;
            }

            time += 5;
        }
    }
}