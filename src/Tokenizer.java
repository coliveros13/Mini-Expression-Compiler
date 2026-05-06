import java.util.ArrayList;
import java.util.List;

public class Tokenizer {
    private String input;
    private int position;

    public Tokenizer(String input) {
        this.input = input;
        this.position = 0;

    }
    //ex input: (3 + 2) * 5 - 1
    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();
        //loop throught input and build tokens
        while (position < input.length()) {
            char current = currentChar();
            if (current == ' ') {
                advance();
                continue;
            }
            else if (Character.isDigit(current)) {
                tokens.add(number());
                continue;
            }
            //+ - * / (=LPARENT )=RPARENT else error
            else if (current == '+') {
                tokens.add(new Token(TokenType.PLUS, "+"));
            }
            else if (current == '-') {
                tokens.add(new Token(TokenType.MINUS, "-"));
            }
            else if (current == '*') {
                tokens.add(new Token(TokenType.MULTIPLY, "*"));
            }
            else if (current == '/') {
                tokens.add(new Token(TokenType.DIVIDE, "/"));
            }
            else if (current == '(') {
                tokens.add(new Token(TokenType.LPARENT, "("));
            }
            else if (current == ')') {
                tokens.add(new Token(TokenType.RPARENT, ")"));
            }
            else {
                throw new RuntimeException("Invalid character: " + current);
            }
            advance();
        }
        return tokens;
    }

    private Token number() {
        //reads multi digit #s
        StringBuilder num = new StringBuilder();
        while ((position < input.length()) && Character.isDigit(currentChar())) {
            num.append(currentChar());
            advance();
        }
        return new Token(TokenType.NUMBER, num.toString());
    }

    private void advance() {
        position += 1;
    }

    private char currentChar() {
        if (position >= input.length()) {
            return '\0';
        }
        else {
            return input.charAt(position);
        }
    }
}