package practice;

public class SumPrimeEx {

    public static void main(String[] args) {
        
        int totalPrimeSum = 0;

        System.out.println("Prime numbers from 2 to 50 and their pair sums from 1 to 20:");

        for (int i = 2; i <= 20; i++) {
            boolean isPrime = true;
            for (int j = 2; j <= i / 2; j++) { // check only up to i/2
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println("Prime: " + i);
                totalPrimeSum += i;

                // Find pairs of numbers from 1 to 20 whose sum equals the prime
                for (int k = 1; k <= 20; k++) {
                    for (int a = k + 1; a <= 20; a++) {
                        if (k + a == i) {
                            System.out.println("Pair: " + k + " + " + a + " = " + i);
                        }
                    }
                }
            }
        }

        System.out.println("Sum of all primes from 2 to 20: " + totalPrimeSum);
    }
}
