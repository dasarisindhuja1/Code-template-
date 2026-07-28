class ModUtils {
    // Standard competitive programming modulus (10^9 + 7)
    static final long MOD = 1_000_000_007;

    // Modular Addition: (a + b) % MOD
    static long modAdd(long a, long b) {
        return (a % MOD + b % MOD) % MOD;
    }

    // Modular Subtraction: (a - b) % MOD (handles negative results safely)
    static long modSub(long a, long b) {
        return ((a % MOD - b % MOD) + MOD) % MOD;
    }

    // Modular Multiplication: (a * b) % MOD
    static long modMul(long a, long b) {
        return ((a % MOD) * (b % MOD)) % MOD;
    }

    // Binary Exponentiation / Power: (base^exp) % MOD in O(log exp) time
    static long modPow(long base, long exp) {
        long res = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) res = (res * base) % MOD;
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return res;
    }

    // Modular Inverse: Using Fermat's Little Theorem (requires MOD to be prime)
    static long modInverse(long n) {
        return modPow(n, MOD - 2);
    }

    // Modular Division: (a / b) % MOD => (a * b^-1) % MOD
    static long modDiv(long a, long b) {
        return modMul(a, modInverse(b));
    }
    }
