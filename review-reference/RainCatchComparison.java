// AI-assisted learning/reference code; this is not student-authored checkpoint work.
import java.util.Arrays;

class RainCatchComparison {
    public static long rainfallDirect(long[] daily, int left, int right) {
        if (daily == null || left < 0 || right >= daily.length || left > right) {
            throw new IllegalArgumentException("Invalid inclusive range");
        }
        long total = 0;
        for (int i = left; i <= right; i++) total += daily[i];
        return total;
    }

    public static long waterDirect(int[] heights) {
        if (heights == null) return 0L;
        long total = 0L;
        for (int i = 0; i < heights.length; i++) {
            int leftMax = heights[i], rightMax = heights[i];
            for (int j = 0; j < i; j++) leftMax = Math.max(leftMax, heights[j]);
            for (int j = i + 1; j < heights.length; j++) rightMax = Math.max(rightMax, heights[j]);
            total += (long) Math.min(leftMax, rightMax) - heights[i];
        }
        return total;
    }

    private static int rangeChecks = 0, roofChecks = 0;
    private static void checkRain(long[] a) {
        long[] prefix = RainCatchProject.buildRainfallPrefix(a);
        for (int l = 0; l < a.length; l++) {
            for (int r = l; r < a.length; r++) {
                long direct = rainfallDirect(a, l, r);
                long efficient = RainCatchProject.rainfallOverPeriod(prefix, l, r);
                if (direct != efficient) throw new AssertionError("Rainfall: " + Arrays.toString(a));
                rangeChecks++;
            }
        }
    }
    private static void checkRoof(int[] a) {
        long direct = waterDirect(a);
        long efficient = RainCatchProject.waterTrapped(a);
        if (direct != efficient) throw new AssertionError("Roof: " + Arrays.toString(a));
        roofChecks++;
    }
    private static void enumerate(int[] heights, int position) {
        if (position == heights.length) {
            long[] rain = new long[heights.length];
            for (int i = 0; i < heights.length; i++) rain[i] = heights[i];
            checkRain(rain);
            checkRoof(heights);
            return;
        }
        for (int h = 0; h <= 4; h++) {
            heights[position] = h;
            enumerate(heights, position + 1);
        }
    }

    public static void main(String[] args) {
        long[] rain = {0,12,35,60,8,0,22,41};
        int[][] ranges = {{1,4},{0,7},{7,7},{5,5}};
        long[] expected = {115,178,41,0};
        long[] direct = new long[ranges.length];
        for (int i = 0; i < ranges.length; i++) {
            direct[i] = rainfallDirect(rain, ranges[i][0], ranges[i][1]);
        }
        long[] efficient = RainCatchProject.answerRainfallQueries(rain, ranges);
        if (!Arrays.equals(direct, expected) || !Arrays.equals(efficient, expected)) throw new AssertionError("M3 example");
        System.out.println("M3 direct: " + Arrays.toString(direct));
        System.out.println("M3 prefix: " + Arrays.toString(efficient));
        int[][] roofs = {{12,4,7,2,9,3,3,15,6,8,1,10},{3,0,3},{0,1,2,3},{4,2,0,3,2,5},{5},{Integer.MAX_VALUE,0,0,Integer.MAX_VALUE}};
        long[] waterExpected = {59,3,0,9,0,4294967294L};
        for (int i = 0; i < roofs.length; i++) {
            long b = waterDirect(roofs[i]), t = RainCatchProject.waterTrapped(roofs[i]);
            if (b != waterExpected[i] || t != waterExpected[i]) throw new AssertionError("M4 example " + i);
            System.out.printf("M4 case %d: baseline=%d, two pointers=%d%n",i+1,b,t);
        }
        for (int n=0;n<=6;n++) enumerate(new int[n],0);
        checkRain(new long[]{Integer.MAX_VALUE,Integer.MAX_VALUE,0,14});
        checkRoof(new int[]{Integer.MAX_VALUE,0,0,Integer.MAX_VALUE});
        System.out.printf("M3: %,d range comparisons passed; M4: %,d arrays passed%n",rangeChecks,roofChecks);
    }
}
