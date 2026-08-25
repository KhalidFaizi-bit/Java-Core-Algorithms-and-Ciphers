# 🧬 Java String Algorithms & Ciphers

A collection of Java utility programs implementing fundamental string transformations, bioinformatics DNA sequence complementing, and positional Caesar cipher encryption.

---

## Programs Included

### 1. DNA Sequence Complementer (`DNA.java`)
- Generates the complementary DNA strand by transcribing canonical base pairs:
  - `A` $\leftrightarrow$ `T`
  - `C` $\leftrightarrow$ `G`
- Preserves non-base characters and utilizes Java enhanced switch expressions for clean, efficient lookup.

### 2. Positional Caesar Cipher (`CustomCipher.java`)
- Implements an alternating Caesar cipher encryption scheme:
  - **Even indices (0, 2, 4, ...):** Shift +2 positions forward.
  - **Odd indices (1, 3, 5, ...):** Shift -3 positions backward.
- Preserves upper/lowercase character casing and full alphabet wrap-around modulo arithmetic.
- Leaves non-alphabetic characters (spaces, punctuation, symbols) unmodified.

---

## Getting Started

### Prerequisites

- Java Development Kit (JDK 14 or higher recommended for switch expression support).

### Compilation & Execution

1. Clone the repository:
   ```bash
   git clone [https://github.com/KhalidFaizi-bit/Java-Core-Algorithms-and-Ciphers.git](https://github.com/KhalidFaizi-bit/Java-Core-Algorithms-and-Ciphers.git)
   cd Java-Core-Algorithms-and-Ciphers
