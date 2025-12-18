# PrimeFibo-Java
rimeFibo – Java program that combines prime number logic with Fibonacci series generation using multi-step filtering and combinations.


## 🧠 Problem Overview

Given two integers `n1` and `n2`:

1. Find all prime numbers between `n1` and `n2`.
2. Generate all possible unique combinations using the prime numbers obtained.
3. From the generated combinations, filter out only the prime numbers.
4. From this second prime list:
   - Find the smallest number (`a`)
   - Find the largest number (`b`)
   - Count the total number of primes
5. Use `a` and `b` as the first two numbers of a Fibonacci series.
6. Generate the Fibonacci series till the count obtained in step 4.
7. Output the last number of the generated Fibonacci series.

---

## 📥 Input Format

- One line containing two space-separated integers `n1` and `n2`

### Example
2 40


---

## 📤 Output

- The last number of the generated Fibonacci series

### Example Output


13158006689

[23, 137, 197, 2311, 3719, ...]


- Smallest prime (a): `23`
- Largest prime (b): `3719`
- Count of primes: `34`

The 34th Fibonacci number generated using `23` and `3719` as the first two terms is:


13158006689
