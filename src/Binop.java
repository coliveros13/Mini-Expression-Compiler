
import jdk.jshell.spi.ExecutionControl;

public class Binop extends Node {
    private Node left;
    private Node right;
    private Token op;

    public Binop(Node left, Token op, Node right) {
        this.left = left;
        this.op = op;
        this.right = right;
    }

    public Node getLeft() {
        return left;
    }

    public Token getOp() {
        return op;
    }

    public Node getRight() {
        return right;
    }

    @Override //recursivly evaluate to create tree
    public double evaluate() {
        double l = left.evaluate();
        double r = right.evaluate();
        if (op.getValue().equals("+")) {
            return l + r;
        }
        if (op.getValue().equals("-")) {
            return l - r;
        }
        if (op.getValue().equals("*")) {
            return l * r;
        }
        if (op.getValue().equals("/")) {
            if (r != 0) {
                return l/r;
            }
            else {
                throw new RuntimeException("Error: Divide by 0");
            }
        }
        throw new RuntimeException("Unknown op: " + op.getValue());
    } 

    @Override
    public String toString() {
        return "(" + left + " " + op.getValue() + " " + right + ")";
    }   
}