import java.util.*;


public class PrimeFibonacci {

    // Method to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        if (num <= 3) return true;
        if (num % 2 == 0 || num % 3 == 0) return false;
        for (int i = 5; i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0) return false;
        }
        return true;
    }

    // Method to find prime numbers in a given range
    public static List<Integer> primesInRange(int n1, int n2) {
        List<Integer> primes = new ArrayList<>();
        for (int i = n1; i <= n2; i++) {
            if (isPrime(i)) {
                primes.add(i);
            }
        }
        return primes;
    }

    // Method to generate all unique combinations of prime numbers
    public static List<List<Integer>> generateCombinations(List<Integer> primes) {
        List<List<Integer>> combinations = new ArrayList<>();
        int n = primes.size();
        for (int r = 1; r <= n; r++) {
            combinations.addAll(combinationHelper(primes, r, 0, new ArrayList<>()));
        }
        return combinations;
    }

    // Helper method for generating combinations
    private static List<List<Integer>> combinationHelper(List<Integer> primes, int r, int start, List<Integer> current) {
        List<List<Integer>> result = new ArrayList<>();
        if (current.size() == r) {
            result.add(new ArrayList<>(current));
            return result;
        }
        for (int i = start; i < primes.size(); i++) {
            current.add(primes.get(i));
            result.addAll(combinationHelper(primes, r, i + 1, current));
            current.remove(current.size() - 1);
        }
        return result;
    }

    // Method to find all prime numbers from the combinations
    public static List<Integer> primeCombinations(List<List<Integer>> combinations) {
        List<Integer> primes = new ArrayList<>();
        for (List<Integer> comb : combinations) {
            String concatenated = String.join("", comb.stream().map(String::valueOf).toArray(String[]::new));
            int number = Integer.parseInt(concatenated);
            if (isPrime(number)) {
                primes.add(number);
            }
        }
        return primes;
    }

    // Method to generate Fibonacci series
    public static List<Integer> fibonacciSeries(int a, int b, int count) {
        List<Integer> fibs = new ArrayList<>();
        if (count <= 0) return fibs;
        fibs.add(a);
        if (count == 1) return fibs;
        fibs.add(b);
        while (fibs.size() < count) {
            int next = fibs.get(fibs.size() - 1) + fibs.get(fibs.size() - 2);
            fibs.add(next);
        }
        return fibs;
    }

    // Main method
    public static void main(String[] args) {
        // Define your range here
        int n1 = 10; // Example start of range
        int n2 = 30; // Example end of range

        // Step 1: Find prime numbers between n1 and n2
        List<Integer> primes = primesInRange(n1, n2);
        System.out.println("Primes in range: " + primes);

        // Step 2: Generate all unique combinations of these prime numbers
        List<List<Integer>> combinations = generateCombinations(primes);
        System.out.println("Combinations: " + combinations);

        // Step 3: Find prime numbers from the combinations
        List<Integer> primeCombs = primeCombinations(combinations);
        System.out.println("Prime combinations: " + primeCombs);

        // Step 4: Find smallest and largest number from the list
        if (primeCombs.isEmpty()) {
            System.out.println("No prime numbers found in combinations.");
            return;
        }
        int smallest = Collections.min(primeCombs);
        int largest = Collections.max(primeCombs);
        int count = primeCombs.size();

        // Step 5: Generate Fibonacci series
        List<Integer> fibs = fibonacciSeries(smallest, largest, count);
        System.out.println("Fibonacci series: " + fibs);

        // Step 6: Print the last number of the Fibonacci series
        if (fibs.isEmpty()) {
            System.out.println("Fibonacci series is empty.");
        } else {
            System.out.println("The last number of the Fibonacci series is: " + fibs.get(fibs.size() - 1));
        }
    }
}
