
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int minPrice = Integer.MAX_VALUE;
        int maxFactor = 0;

        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
            maxFactor = Math.max(maxFactor, item[0]);
        }

        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        for (int i = 1; i <= maxFactor; i++) {
            for (int j = 2 * i; j <= maxFactor; j += i) {
                freq[i] += freq[j];
            }
        }

        Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        long remaining = budget;
        long ans = 0;

        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            if (price > 2L * minPrice) {
                break;
            }

            int freeCount = freq[factor] - 1;

            if (freeCount <= 0) {
                continue;
            }

            long take = Math.min(
                (long) freeCount,
                remaining / price
            );

            ans += 2 * take;
            remaining -= take * price;
        }

        ans += remaining / minPrice;

        return (int) ans;
    }
}

