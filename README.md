````md
# Mini-Expression-Compiler

A mini expression compiler built in Java that tokenizes, parses, builds and displays a binary tree, and evaluates any basic arithmetic expression.

---

## Project Summary

This compiler takes a user-inputted arithmetic expression and simulates the core phases of compilation in 3 stages.

The string expression is tokenized and broken down into tokens (numbers, operators, and parentheses). These are fed to the parser which "eats" the tokens and creates an abstract syntax tree by creating, holding, and ordering ASTNodes.

The evaluator then walks down the tree, computes the result, and returns the evaluation.

Multiple catches are in place for possible input/runtime errors. The code also contains comments explaining important methods and logic.

---

## Instructions

### Running in VS Code Bash Terminal

Navigate to the source folder if needed:

```bash
cd src
````

Compile:

```bash
javac Main.java Node.java NumberNode.java Binop.java Unop.java Parser.java Token.java Tokenizer.java TokenType.java
```

Run:

```bash
java Main
```

---

## Supported Features

* Supported operators:

  * `+`
  * `-`
  * `*`
  * `/`
  * `()`

* Can handle:

  * Negative numbers
  * Multi-digit numbers

Compile and run `Main` in any IDE with JDK installed.

The terminal will prompt:

```text
Input expression:
```

Enter your arithmetic expression using the supported operators.

The terminal will respond with:

* The input expression
* Tokenized tokens
* A `"Parse Successful"` message
* An abstract syntax tree
* Final evaluation result

### Tree Format

* `--` represents right branches (and the root)
* `|--` represents left branches
* Indentation represents tree depth

Unsupported characters or invalid syntax will return an error message.

---

# Example Inputs

## Example 1

### Input

```text
(10 * 2) + 1
```

### Output

```text
Input expression:
(10 * 2) + 1

Tokens: [(, 10, *, 2, ), +, 1]

Parse Successful

Tree:
`-- +
    |-- *
    |   |-- 10.0
    |   `-- 2.0
    `-- 1.0

Evaluation Result: 21.0
```

---

## Example 2

### Input

```text
-5
```

### Output

```text
Input expression:
-5

Tokens: [-, 5]

Parse Successful

Tree:
`-- (-)
    `-- 5.0

Evaluation Result: -5.0
```

---

## Example 3 (Error)

### Input

```text
abc
```

### Output

```text
Input expression:
abc

Error: Invalid character: a
```

---

## Example 4 (Error)

### Input

```text
2 +
```

### Output

```text
Input expression:
2 +

Tokens: [2, +]

Error: Invalid syntax at: +
```

```
```

