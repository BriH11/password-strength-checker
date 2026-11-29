# 🔐 Password Strength Checker

A Java command-line program that rates how strong a password is and explains exactly what makes it weak and how to improve it.

## Project Goal

Many people create weak or reused passwords without realizing how easy they are to crack, and most websites just say "weak" without explaining why. This project checks a password, gives it a strength rating, and gives specific tips to make it stronger. I'm building it because I'm interested in cybersecurity and want to understand how password security actually works.

## Features

### MVP (Version 1.0) ✅
- **Length check:** flags passwords shorter than 8 characters
- **Character variety check:** checks for uppercase letters, lowercase letters, numbers, and symbols
- **Common password check:** compares the password against a list of 10,000 common passwords
- **Strength rating:** outputs **Weak**, **Medium**, or **Strong**
- **Explanations and tips:** explains each problem found and how to fix it
- **Input loop:** checks as many passwords as you want until you type `quit`

### Version 2.0 ✅
- **Pattern detection:** flags repeated characters (like `aaa`) and sequences (like `123` or `abc`)

## How Scoring Works

Each check that passes earns 1 point (max 5/5):

| Check | +1 point if... |
|---|---|
| Length | 8 or more characters |
| Letters | has both uppercase and lowercase |
| Numbers | has at least one number |
| Symbols | has at least one symbol |
| Common | is **not** on the common password list |

| Score | Rating |
|---|---|
| 0–2 | Weak |
| 3–4 | Medium |
| 5 | Strong |

**Extra rules:** a common password is always **Weak**, and a password with a pattern can't be higher than **Medium**.

## How to Run

You need Java (JDK 11 or newer) installed.

From the main project folder:

```bash
javac -d out src/PasswordChecker.java
java -cp out PasswordChecker
```

Type a password and press Enter. Type `quit` to exit.

## Example

```
Enter a password (or type 'quit'): sunflower7
Strength: Medium (3/5)
Tips to make it stronger:
- Use both uppercase and lowercase letters.
- Add a symbol like ! or #.

Enter a password (or type 'quit'): Sunflower7!
Strength: Strong (5/5)
Nice! No problems found.
```

## Future Plans

- Estimated time to crack the password
- Strong password generator
- Hidden password input while typing
- Flagging personal info (like a name or birth year) in the password

## Tech Stack

- **Language:** Java
- **Built-in Java classes:** `Scanner`, `Character`, `BufferedReader` / `FileReader`, `HashSet`, `ArrayList`
- **External libraries:** none
- **Data:** `data/common-passwords.txt`, the 10,000 most common passwords (from [SecLists](https://github.com/danielmiessler/SecLists))
- **Tools:** Git, GitHub, terminal

> 🔒 **Privacy note:** Passwords you check are never saved. They're only checked in memory while the program runs.

## Known Limitations

- A password that isn't in the top 10,000 list (like `Password1!`) can still score Strong even though it's easy to guess.
- Pattern detection only catches 3+ characters in a row, and doesn't catch backwards sequences like `321`.

## Project Structure

```
password-strength-checker/
├── src/          # PasswordChecker.java
├── data/         # common-passwords.txt
├── docs/         # Eisenhower Matrix and System Diagram
└── README.md
```

## Design Docs

- [Eisenhower Matrix](docs/eisenhower-matrix.pdf)
- [System Diagram](docs/system-diagram.png)

## Author

Briana Harvey, Purdue University