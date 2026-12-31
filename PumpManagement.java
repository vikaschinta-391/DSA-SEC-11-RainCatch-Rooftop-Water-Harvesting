
import java.util.ArrayDeque;
import java.util.Deque;

public class PumpManagement {

    // Finds the minimum pump capacity needed to finish within given days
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

    // Checks whether pumping can finish within the given days
    private static boolean canPumpWithinDays(
            int[] collections, int days, long capacity) {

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

    // Finds the largest rectangular roof area
    public static long largestFlatRoofArea(int[] heights) {

        if (heights == null || heights.length == 0) {
            return 0L;
        }

        Deque<Integer> stack = new ArrayDeque<>();
        long maxArea = 0L;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {

            int currHeight = (i == n) ? 0 : heights[i];

            while (!stack.isEmpty() &&
                   currHeight < heights[stack.peek()]) {

                int h = heights[stack.pop()];

                int leftBoundary =
                        stack.isEmpty() ? -1 : stack.peek();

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
}