class Solution {

    public double myPow(double x, int n) {

        long power = n;

        if(power < 0) {
            power = -power;
        }

        double ans = solve(x, power);

        if(n < 0) {
            return 1.0 / ans;
        }

        return ans;
    }

    static double solve(double x, long n) {

        if(n == 0) {
            return 1.0;
        }

        double half = solve(x, n / 2);

        if(n % 2 == 0) {
            return half * half;
        }

        return half * half * x;
    }
}