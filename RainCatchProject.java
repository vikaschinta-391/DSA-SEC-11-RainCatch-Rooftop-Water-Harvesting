import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class RainCatchProject {

    public static class BandSummary {
        public final int mostFrequentBand;
        public final int maxCount;
        public final int distinctBands;

        public BandSummary(int mostFrequentBand, int maxCount, int distinctBands) {
            this.mostFrequentBand = mostFrequentBand;
            this.maxCount = maxCount;
            this.distinctBands = distinctBands;
        }
    }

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
            if (next > bestCount || (next == bestCount && b < bestBand)) {
                bestCount = next;
                bestBand = b;
            }
        }
        return new BandSummary(bestBand, bestCount, freq.size());
    }

    public static int floodedRegionSize(String[] grid, int startR, int startC) {
        if (grid == null || grid.length == 0 || grid[0].isEmpty()) {
            return 0;
        }
        int rows = grid.length;
        int cols = grid[0].length();
        if (startR < 0 || startR >= rows || startC < 0 || startC >= cols) {
            return 0;
        }
        if (grid[startR].charAt(startC) != '.') {
            return 0;
        }
        boolean[][] visited = new boolean[rows][cols];
        return floodDfs(grid, startR, startC, visited);
    }

    private static int floodDfs(String[] grid, int r, int c, boolean[][] visited) {
        int rows = grid.length;
        int cols = grid[0].length();
        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            return 0;
        }
        if (visited[r][c] || grid[r].charAt(c) != '.') {
            return 0;
        }
        visited[r][c] = true;
        int area = 1;
        area += floodDfs(grid, r - 1, c, visited);
        area += floodDfs(grid, r + 1, c, visited);
        area += floodDfs(grid, r, c - 1, visited);
        area += floodDfs(grid, r, c + 1, visited);
        return area;
    }

    public static long[] buildRainfallPrefix(long[] dailyMm) {
        int n = dailyMm == null ? 0 : dailyMm.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + dailyMm[i];
        }
        return prefix;
    }

    public static long rainfallOverPeriod(long[] prefix, int left, int right) {
        if (prefix == null || prefix.length <= 1) {
            return 0L;
        }
        int n = prefix.length - 1;
        if (left < 0 || right >= n || left > right) {
            throw new IllegalArgumentException("Invalid range [" + left + ", " + right + "]");
        }
        return prefix[right + 1] - prefix[left];
    }

    public static long[] answerRainfallQueries(long[] dailyMm, int[][] queries) {
        long[] prefix = buildRainfallPrefix(dailyMm);
        long[] ans = new long[queries.length];
        for (int i = 0; i < queries.length; i++) {
            ans[i] = rainfallOverPeriod(prefix, queries[i][0], queries[i][1]);
        }
        return ans;
    }

    public static long waterTrapped(int[] heights) {
        if (heights == null || heights.length < 3) {
            return 0L;
        }
        int left = 0;
        int right = heights.length - 1;
        int leftMax = heights[left];
        int rightMax = heights[right];
        long trapped = 0L;

        while (left < right) {
            if (leftMax <= rightMax) {
                left++;
                if (heights[left] > leftMax) {
                    leftMax = heights[left];
                } else {
                    trapped += (long) leftMax - heights[left];
                }
            } else {
                right--;
                if (heights[right] > rightMax) {
                    rightMax = heights[right];
                } else {
                    trapped += (long) rightMax - heights[right];
                }
            }
        }
        return trapped;
    }

    public static long minPumpCapacity(int[] collections, int days) {
        if (collections == null || collections.length == 0 || days <= 0) {
            return 0L;
        }
        long low = 0L;
        long high = 0L;
        for (int c : collections) {
            if (c > low) {
                low = c;
            }
            high += c;
        }

        long answer = high;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (canPumpWithinDays(collections, days, mid)) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }

    private static boolean canPumpWithinDays(int[] collections, int days, long capacity) {
        int usedDays = 1;
        long currentLoad = 0L;
        for (int c : collections) {
            if (c > capacity) {
                return false;
            }
            if (currentLoad + c > capacity) {
                usedDays++;
                currentLoad = c;
                if (usedDays > days) {
                    return false;
                }
            } else {
                currentLoad += c;
            }
        }
        return true;
    }

    public static long largestFlatRoofArea(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0L;
        }
        Deque<Integer> stack = new ArrayDeque<>();
        long maxArea = 0L;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {
            int currHeight = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && currHeight < heights[stack.peek()]) {
                int h = heights[stack.pop()];
                int leftBoundary = stack.isEmpty() ? -1 : stack.peek();
                int width = i - leftBoundary - 1;
                long area = (long) h * width;
                if (area > maxArea) {
                    maxArea = area;
                }
            }
            stack.push(i);
        }
        return maxArea;
    }

    private static int[] readIntArray(Scanner sc, String prompt) {
        System.out.println(prompt);
        int n = Integer.parseInt(sc.nextLine().trim());
        int[] arr = new int[n];
        if (n > 0) {
            System.out.println("Enter " + n + " integers separated by spaces:");
            String[] parts = sc.nextLine().trim().split("\\s+");
            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(parts[i]);
            }
        }
        return arr;
    }

    private static long[] readLongArray(Scanner sc, String prompt) {
        System.out.println(prompt);
        int n = Integer.parseInt(sc.nextLine().trim());
        long[] arr = new long[n];
        if (n > 0) {
            System.out.println("Enter " + n + " numbers separated by spaces:");
            String[] parts = sc.nextLine().trim().split("\\s+");
            for (int i = 0; i < n; i++) {
                arr[i] = Long.parseLong(parts[i]);
            }
        }
        return arr;
    }

    private static void runTests() {
        BandSummary b1 = rainfallBandsArray(new int[] { 0, 1, 2, 3, 1, 0, 2, 3, 0 });
        assert b1.mostFrequentBand == 0 && b1.maxCount == 3 && b1.distinctBands == 4;
        BandSummary b1Map = rainfallBandsMap(new int[] { 0, 1, 2, 3, 1, 0, 2, 3, 0 });
        assert b1Map.mostFrequentBand == 0 && b1Map.maxCount == 3 && b1Map.distinctBands == 4;

        int puddle = floodedRegionSize(new String[] { "..#.", ".##.", "...#", "#..." }, 0, 0);
        assert puddle == 9;

        long[] rainAns = answerRainfallQueries(
                new long[] { 0, 12, 35, 60, 8, 0, 22, 41 },
                new int[][] { { 1, 4 }, { 0, 7 } }
        );
        assert Arrays.equals(rainAns, new long[] { 115L, 178L });

        assert waterTrapped(new int[] { 12, 4, 7, 2, 9, 3, 3, 15, 6, 8, 1, 10 }) == 59L;
        assert minPumpCapacity(new int[] { 12, 35, 60, 8, 22, 41, 18 }, 4) == 60L;
        assert largestFlatRoofArea(new int[] { 2, 1, 5, 6, 2, 3 }) == 10L;

        assert rainfallBandsArray(new int[] {}).maxCount == 0;
        assert floodedRegionSize(new String[] { "#." }, 0, 0) == 0;
        assert waterTrapped(new int[] { 5 }) == 0L;
        assert largestFlatRoofArea(new int[] { 7 }) == 7L;

        System.out.println("All worked examples and edge cases passed!");
    }

    private static void printMenu() {
        System.out.println("\n=== RainCatch: Rooftop Water Harvesting ===");
        System.out.println("1. Rainfall bands");
        System.out.println("2. Flooded region");
        System.out.println("3. Rainfall over a period");
        System.out.println("4. Water trapped");
        System.out.println("5. Pump capacity");
        System.out.println("6. Largest flat roof area");
        System.out.println("7. Run automated tests");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    public static void main(String[] args) {
        if (args.length > 0 && "test".equalsIgnoreCase(args[0])) {
            runTests();
            return;
        }

        Scanner sc = new Scanner(System.in);
        while (true) {
            printMenu();
            if (!sc.hasNextLine()) {
                break;
            }
            String choice = sc.nextLine().trim();
            if ("0".equals(choice)) {
                System.out.println("Exiting RainCatch.");
                break;
            }

            try {
                switch (choice) {
                    case "1": {
                        int[] bands = readIntArray(sc, "Enter number of days:");
                        BandSummary arrRes = rainfallBandsArray(bands);
                        BandSummary mapRes = rainfallBandsMap(bands);
                        System.out.println("Array count -> most frequent=" + arrRes.mostFrequentBand
                                + " (count " + arrRes.maxCount + "), distinct=" + arrRes.distinctBands);
                        System.out.println("Map count   -> most frequent=" + mapRes.mostFrequentBand
                                + " (count " + mapRes.maxCount + "), distinct=" + mapRes.distinctBands);
                        break;
                    }
                    case "2": {
                        System.out.println("Enter number of rows:");
                        int rows = Integer.parseInt(sc.nextLine().trim());
                        String[] grid = new String[rows];
                        System.out.println("Enter each row (. for flooded, # for wall):");
                        for (int r = 0; r < rows; r++) {
                            grid[r] = sc.nextLine().trim();
                        }
                        System.out.println("Enter start row and start col:");
                        String[] start = sc.nextLine().trim().split("\\s+");
                        int sr = Integer.parseInt(start[0]);
                        int scCol = Integer.parseInt(start[1]);
                        System.out.println("Flooded region size: " + floodedRegionSize(grid, sr, scCol));
                        break;
                    }
                    case "3": {
                        long[] daily = readLongArray(sc, "Enter number of days:");
                        System.out.println("Enter number of queries:");
                        int q = Integer.parseInt(sc.nextLine().trim());
                        int[][] queries = new int[q][2];
                        for (int i = 0; i < q; i++) {
                            System.out.println("Enter query " + (i + 1) + " start and end index (0-based):");
                            String[] parts = sc.nextLine().trim().split("\\s+");
                            queries[i][0] = Integer.parseInt(parts[0]);
                            queries[i][1] = Integer.parseInt(parts[1]);
                        }
                        long[] results = answerRainfallQueries(daily, queries);
                        System.out.println("Period totals: " + Arrays.toString(results));
                        break;
                    }
                    case "4": {
                        int[] heights = readIntArray(sc, "Enter number of terrace segments:");
                        System.out.println("Water trapped: " + waterTrapped(heights));
                        break;
                    }
                    case "5": {
                        int[] collections = readIntArray(sc, "Enter number of collection batches:");
                        System.out.println("Enter available pumping days:");
                        int days = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("Minimum daily pump capacity: " + minPumpCapacity(collections, days));
                        break;
                    }
                    case "6": {
                        int[] heights = readIntArray(sc, "Enter number of roof columns:");
                        System.out.println("Largest flat roof area: " + largestFlatRoofArea(heights));
                        break;
                    }
                    case "7": {
                        runTests();
                        break;
                    }
                    default: {
                        System.out.println("Invalid choice. Pick 0–7.");
                        break;
                    }
                }
            } catch (Exception ex) {
                System.out.println("Input error: " + ex.getMessage());
            }
        }
        sc.close();
    }
}