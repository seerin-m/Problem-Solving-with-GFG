public class Sqrt {
    public static void main(String[] args) {
        int n = 20;

        if (n == 0 || n == 1) {
            System.out.println(n);
            return;
        }

        int low = 1;
        int high = n;
        int ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            long square = (long) mid * mid;

            if (square == n) {
                System.out.println(mid);
                return;
            } else if (square < n) {
                ans = mid;        // Current best floor square root
                low = mid + 1;    // Try for a larger one
            } else {
                high = mid - 1;   // Search left half
            }
        }

        System.out.println(ans);
    }
}