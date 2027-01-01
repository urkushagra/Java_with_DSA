public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1, right = n;
        while (left < right) {
            int mid = left + (right - left) / 2; // prevent overflow
            if (isBadVersion(mid)) {
                right = mid; // could be the first bad version
            } else {
                left = mid + 1; // move to the right side
            }
        }
        return left; // or right, both are same here
    }
}
