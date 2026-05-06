public class Unop extends Node {
    private Token op;
    private Node operand;

    public Unop (Token op, Node operand) {
        this.op = op;
        this.operand = operand;
    }

    public Token getOperator() {
        return op;
    }

    public Node getOperand() {
        return operand;
    }
    @Override
    public double evaluate() {
        return -operand.evaluate();
    }

    @Override
    public String toString() {
        return "(" + op.getValue() + operand + ")";
    }
}