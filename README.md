# Mini-Expression-Compiler 
A mini expression compiler built in java that tokenizes, parses, builds and displays a binary tree, and evaluates any basic arithmetic expression. 

## Project Summary
This compiler takes a user inputted arithmetic expression and simulates the core phases of compilation in 3 stages. The string expression is tokenized and broken down into tokens (numbers, operator and parentheses. These are fed to the parser which "eats" the tokens and creates an abstract syntax tree by creating, holding and ordering (AST)Nodes. The abstract method evaluator then walks down the tree and computes and returns the evaluation. Multiples catches are in place in case of possible input or errors when running. Code contains comments explaining some methods and lines.

## Instructions:
Running in VS Code bash terminal: 
Navigate to folder if needed: cd src
Compile: javac Main.java Node.java NumberNode.java Binop.java Unop.java Parser.java Token.java Tokenizer.java TokenType.java 
Run Main: java Main

  Supported operators: +, -, *, /, () 
  Can: Take negative and multi-digit numbers
Compile and run main in IDE (built in VS Code) of choice with JDK installed. Terminal should prompt: "Input expression: ". Input your expression using the supported opperators.
Terminal will respond with the expression, the tokenized tokens, a "Parse Successful" message and an abstract syntax tree. '-- represents right branches (also root), |-- represents left branches, and depth of tree is shown by indentation. Unsupported characters or operator will give and error message. 

## Example Inputs: 
Example Input: (10 * 2) + 1
Output:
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

Example Input: -5
Output:
Input expression: 
-5
Tokens: [-, 5]
Parse Successful
Tree:
`-- (-)
    `-- 5.0
Evaluation Result: -5.0

Example Input (error): abc
Output:
Input expression: 
abc
Error: Invalid character: a

Example Input (error): 2 +
Input expression: 
2 +
Tokens: [2, +]
Error: Invalid syntax at: 
