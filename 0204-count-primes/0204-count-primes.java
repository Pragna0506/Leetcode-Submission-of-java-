class Solution {
    public int countPrimes(int n) {

        // Numbers less than 2 are not prime
        if (n <= 2) {
            return 0;
        }

        // Create an array to mark prime and non-prime numbers
        boolean[] isPrime = new boolean[n];

        // Initially mark all numbers as prime
        for (int i = 2; i < n; i++) {
            isPrime[i] = true;
        }

        // Check numbers up to square root of n
        for (int i = 2; i * i < n; i++) {

            // If the number is prime
            if (isPrime[i]) {

                // Mark all multiples of i as non-prime
                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // Count all prime numbers
        int count = 0;

        for (int i = 2; i < n; i++) {
            if (isPrime[i]) {
                count++;
            }
        }

        return count;
    }
}