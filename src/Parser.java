import java.util.List;

public class Parser {
    private List<Token> tokens;
    private int position;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
        this.position = 0;
    }
    public Node parse() {
        return parseExpression();
    }

    private Node parseExpression() {
        Node left = parseTerm();

        while ((currentToken().getType() == TokenType.PLUS) || (currentToken().getType() == TokenType.MINUS)) {
            Token op = currentToken();
            eat(op.getType());
            Node right = parseTerm();
            left = new Binop(left, op, right); 
        }
        return left;
    }

    private Node parseTerm() {
        Node left = parseFactor();

        while ((currentToken().getType() == TokenType.MULTIPLY) || (currentToken().getType() == TokenType.DIVIDE)) {
            Token op = currentToken();
            eat(op.getType());
            Node right = parseFactor();
            left = new Binop(left, op, right);
        }
        return left; 
    }

    private Node parseFactor() {
        Token token = currentToken();
        //nums
        if (token.getType() == TokenType.NUMBER) {
            eat(TokenType.NUMBER);
            return new NumberNode(Double.parseDouble(token.getValue()));
        }
        //expression
        else if (token.getType() == TokenType.LPARENT) {
            eat(TokenType.LPARENT);
            Node node = parseExpression();
            eat(TokenType.RPARENT);
            return node;
        }
        //neg num
        else if (token.getType() == TokenType.MINUS) {
            eat(TokenType.MINUS);
            Node node = parseFactor();
            return new Unop(token, node);
        }
        //handle errors
        throw new RuntimeException("Invalid syntax at: " + token.getValue());
    }

    private void eat(TokenType type) {
        if (currentToken().getType() == type) {
            position++;
        }
        else {
            throw new RuntimeException("Unexpected token: " + currentToken().getValue());
        }
    }

    private Token currentToken() {
        if (position >= tokens.size()) {
            return new Token(TokenType.EOI, ""); //protects against running out of tokens error
        }
        
        return tokens.get(position);
    }
}