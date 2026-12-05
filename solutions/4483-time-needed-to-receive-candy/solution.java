class Solution {
    public int candyDistribution(int a, int b) {
        b = b + 1;
        if (b <= 8 || a + b <= 12) {
            return 0;
        }
        int count = Math.min(a / 4, b / 8);
        a -= count * 4;
        b -= count * 8;

        if (b == 0) {
            return (count - 1) * 5;
        }

        int t = count * 5;

        while (b > 0) {
            int adultTake = Math.min(4, a);
            a -= adultTake;

            int childTake = 8 + (4 - adultTake);
            b -= childTake;

            if (b <= 0) {
                return t;
            }
            t += 5;
        }

        return t;
    }
}
