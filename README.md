# Java Competitive Programming & LeetCode Template

A lightweight, boilerplate setup optimized for speed and accuracy during coding contests.

## 🚀 Included Features

- **`ModUtils`**: Fast, overflow-safe modular arithmetic methods.
- Handles negative results seamlessly within subtraction operations.
- Includes `O(log N)` Modular Inverse and Division using Fermat's Little Theorem.

## 🛠️ Usage Quick Reference

Default Modulus Base: `10^9 + 7` (Change `MOD` in `ModUtils.java` if the problem requires `998244353`).

```java
// Examples:
long addition       = ModUtils.modAdd(a, b);
long subtraction    = ModUtils.modSub(a, b);
long multiplication = ModUtils.modMul(a, b);
long division       = ModUtils.modDiv(a, b); // Calculates (a / b) % MOD
long power          = ModUtils.modPow(base, exponent);
```


