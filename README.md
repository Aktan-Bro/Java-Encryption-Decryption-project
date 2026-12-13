# String Encryption & Decryption in Java

A console program that encrypts and decrypts text with a **Caesar cipher** and a **Vigenère cipher**, plus 10 extra tools.

## Links

- **Presentation:** https://drive.google.com/file/d/1OSMbZlIGxaTl5ktE8c8cgxsbXSLKJkY5/view?usp=sharing
- **Video demo:** 

## Overview

### Design
The whole program is in one file, `Main.java`, built from small static methods. The `main` method shows a numbered menu in a loop and uses a `switch` to call the right function.

- **Menu:** `menyu()` prints the options, `main()` reads the choice and calls a function.
- **Input helpers:** `chitatChislo`, `chitatTekst`, `chitatSlovo` read and check what the user types.
- **Ciphers:** `sdvinut` shifts one letter, `tsezar` (Caesar) and `vizhener` (Vigenère) use it for the whole text, `atbash` flips the alphabet.
- **Output:** `pokazat` prints the result, remembers it as the last result and adds it to the history.

If the user presses Enter instead of typing text, the program uses the last result. So a message can be encrypted and then decrypted without typing it again.

### Challenges
- Wrapping letters around the alphabet (Z goes back to A), including negative and very large keys. Solved with `((sdvig % 26) + 26) % 26`.
- Keeping spaces, digits and symbols unchanged.
- In Vigenère, the keyword must move forward only on letters, otherwise decryption gives wrong text.
- Handling wrong input (letters instead of numbers, an empty or invalid keyword) without crashing.

### Improvements
- Support the Russian and Kyrgyz alphabets.
- Add a graphical interface.
- Add stronger algorithms (for example AES).
- Keep the history between runs.

## Algorithms and data structures

**Caesar cipher:** every letter moves by the key. `new = (letter - 'A' + key) % 26 + 'A'` for capital letters, the same with `'a'` for small letters. Decryption uses the negative key.

**Vigenère cipher:** the keyword gives a different shift for each letter. For example `Attack at dawn!` with the keyword `lemon` becomes `Lxfopv ef rnhr!`. Decryption subtracts the same shifts.

**Atbash and ROT13:** Atbash flips the alphabet (A↔Z). ROT13 is Caesar with key 13, so the same function encrypts and decrypts.

**Letter frequency:** for every letter from a to z the program counts how many times it appears in the text.

**Brute force:** tries all 25 Caesar shifts and prints them, so a message with an unknown key can be read.

**Data structures:**
- `String`: texts, keys and results.
- `ArrayList<String>`: history of operations.
- `char` and `int`: letters are handled as numbers, so shifting a letter is simple arithmetic.

## Features

| # | Menu option |
|---|---|
| 1-2 | Caesar encrypt / decrypt |
| 3-4 | Vigenère encrypt / decrypt |
| 5 | ROT13 |
| 6 | Atbash |
| 7 | Caesar brute force |
| 8 | Letter frequency |
| 9 | Text statistics |
| 10 | Reverse text |
| 11 | Random key generator |
| 12 | Save last result to file |
| 13 | Load text from file |
| 14 | History |

## How to run

1. Install the JDK (Java 11 or newer).
2. Open a terminal in the project folder.
3. Compile and run:

```
javac Main.java
java Main
```

4. Type the number of an option and press Enter. Example: `1`, then the text `Hello, World!`, then the key `3`. The result is `Khoor, Zruog!`. To decrypt, choose `2`, press Enter to reuse the last result and enter the same key `3`.

Only English letters are encrypted. Other characters stay unchanged.

## Tests

There are 17 test cases in the `tests` folder. Each case has an input file (`input_XX.txt`, the keys typed by the user) and an output file (`output_XX.txt`, the expected program output).

Run one test by hand:

```
java Main < tests/input_01.txt
```

Run all tests (Linux, macOS or Git Bash on Windows):

```
./run_tests.sh
```

| Test | What it checks | Type |
|---|---|---|
| 01 | Caesar encrypt, key 3 | Normal |
| 02 | Caesar decrypt, key 3 | Normal |
| 03 | Caesar with a negative key and wrap-around (`abc XYZ`, key -3) | Edge |
| 04 | Caesar with a very large key (1000) | Edge |
| 05 | Digits, spaces and symbols stay unchanged | Edge |
| 06 | Vigenère encrypt, keyword `lemon` | Normal |
| 07 | Vigenère decrypt, keyword `lemon` | Normal |
| 08 | ROT13 twice returns the original text | Normal |
| 09 | Atbash twice returns the original text | Normal |
| 10 | Caesar brute force shows all 25 shifts | Normal |
| 11 | Wrong menu number and letters instead of a number | Edge |
| 12 | Invalid keywords (`123`, `!!!`) are rejected | Edge |
| 13 | Empty text | Edge |
| 14 | Text statistics | Normal |
| 15 | History of operations | Normal |
| 16 | Letter frequency | Normal |
| 17 | Reverse text | Normal |

## Screenshots

Main menu:

![Menu](screenshots/1_menu.png)

Caesar cipher, encrypt and decrypt:

![Caesar](screenshots/2_caesar.png)

Vigenère cipher, encrypt and decrypt:

![Vigenere](screenshots/3_vigenere.png)

Caesar brute force:

![Brute force](screenshots/4_bruteforce.png)

Wrong input and history:

![Errors and history](screenshots/5_errors_history.png)

## Project structure

```
Main.java        the program
README.md        this file
run_tests.sh     runs all test cases
tests/           input_XX.txt and output_XX.txt
screenshots/     screenshots of the program
```
