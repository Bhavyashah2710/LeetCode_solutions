class Solution {
    public double myPow(double x, int n) {
        long N = n;
        return (N < 0) ? 1.0 / pow(x, -N) : pow(x, N);
    }

    private double pow(double x, long n) {
        if (n == 0) return 1.0;
        return (n % 2 == 0) ? pow(x * x, n / 2) : x * pow(x * x, n / 2);
    }
}
