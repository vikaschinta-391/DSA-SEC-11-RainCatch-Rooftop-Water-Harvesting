
import java.util.HashMap;
import java.util.Map;

public class RainfallAnalysis {

    // Stores rainfall band results
    public static class BandSummary {
        public final int mostFrequentBand;
        public final int maxCount;
        public final int distinctBands;

        public BandSummary(int band, int count, int distinct) {
            mostFrequentBand = band;
            maxCount = count;
            distinctBands = distinct;
        }
    }

    // Counts rainfall bands using an array
    public static BandSummary rainfallBandsArray(int[] bands) {

        if (bands == null || bands.length == 0) {
            return new BandSummary(-1, 0, 0);
        }

        int maxBand = 0;

        for (int b : bands) {
            if (b > maxBand) {
                maxBand = b;
            }
        }

        int[] counts = new int[maxBand + 1];

        for (int b : bands) {
            counts[b]++;
        }

        int distinct = 0;
        int bestBand = 0;
        int bestCount = -1;

        for (int b = 0; b <= maxBand; b++) {
            if (counts[b] > 0) {
                distinct++;

                if (counts[b] > bestCount) {
                    bestCount = counts[b];
                    bestBand = b;
                }
            }
        }

        return new BandSummary(bestBand, bestCount, distinct);
    }

    // Counts rainfall bands using HashMap
    public static BandSummary rainfallBandsMap(int[] bands) {

        if (bands == null || bands.length == 0) {
            return new BandSummary(-1, 0, 0);
        }

        Map<Integer, Integer> freq = new HashMap<>();

        int bestBand = bands[0];
        int bestCount = 0;

        for (int b : bands) {
            int next = freq.getOrDefault(b, 0) + 1;
            freq.put(b, next);

            if (next > bestCount ||
                (next == bestCount && b < bestBand)) {

                bestCount = next;
                bestBand = b;
            }
        }

        return new BandSummary(bestBand, bestCount, freq.size());
    }

    // Builds prefix sum array
    public static long[] buildRainfallPrefix(long[] dailyMm) {

        int n = dailyMm == null ? 0 : dailyMm.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + dailyMm[i];
        }

        return prefix;
    }

    // Calculates rainfall over a selected period
    public static long rainfallOverPeriod(
            long[] prefix, int left, int right) {

        if (prefix == null || prefix.length <= 1) {
        throw new IllegalArgumentException("No rainfall data");
        }

        int n = prefix.length - 1;

        if (left < 0 || right >= n || left > right) {
            throw new IllegalArgumentException(
                "Invalid range [" + left + ", " + right + "]"
            );
        }

        return prefix[right + 1] - prefix[left];
    }

    // Answers multiple rainfall queries
    public static long[] answerRainfallQueries(
            long[] dailyMm, int[][] queries) {

        long[] prefix = buildRainfallPrefix(dailyMm);
        long[] ans = new long[queries.length];

        for (int i = 0; i < queries.length; i++) {
            ans[i] = rainfallOverPeriod(
                prefix, queries[i][0], queries[i][1]
            );
        }

        return ans;
    }
}
