class Solution {
    public int[] closestPrimes(int left, int right) {
        int prevPrime = -1;
        int minDiff = Integer.MAX_VALUE;
        int[] ans = {-1, -1};

        if (left <= 2 && right >= 2) {
            prevPrime = 2;
            left = 3;
        } else if (left % 2 == 0) {
            left++; 
        }

        for (int i = left; i <= right; i += 2) {
            if (isPrime(i)) {
                if (prevPrime != -1) {
                    int diff = i - prevPrime;
                    if (diff < minDiff) {
                        minDiff = diff;
                        ans[0] = prevPrime;
                        ans[1] = i;
                        
                        if (minDiff <= 2) {
                            return ans;
                        }
                    }
                }
                prevPrime = i;
            }
        }

        return ans;
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2 || n == 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int d = 5; d * d <= n; d += 6) {
            if (n % d == 0 || n % (d + 2) == 0) {
                return false;
            }
        }
        return true;
    }
}