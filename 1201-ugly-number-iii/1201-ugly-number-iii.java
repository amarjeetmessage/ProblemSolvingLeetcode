// class Solution {
//     public int nthUglyNumber(int n, int a, int b, int c) {
//         int count = 0;
//         TreeSet<Integer> set = new TreeSet<>();

//         for (long i = 1; i <= 2000000000L; i++) {
//             if (i % a == 0 || i % b == 0 || i % c == 0) {
//                 set.add((int) i);
//                 count++;
//             }

//             if (count == n) {
//                 return set.last();
//             }
//         }

//         return -1;
//     }
// }



class Solution {

    public long gcd(long a, long b) {

        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }

    public long lcm(long a, long b) {

        return (a / gcd(a, b)) * b;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);

        long abc = lcm(ab, c);

        long low = 1;
        long high = 2000000000L;

        long ans = 0;

        while (low <= high) {

            long mid = low + (high - low) / 2;

            long count = mid / a
                       + mid / b
                       + mid / c
                       - mid / ab
                       - mid / bc
                       - mid / ac
                       + mid / abc;

            if (count >= n) {

                ans = mid;
                high = mid - 1;

            } else {

                low = mid + 1;
            }
        }

        return (int) ans;
    }
}