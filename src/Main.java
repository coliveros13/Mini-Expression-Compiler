import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input expression: ");
        String input = scanner.nextLine(); //collects user input

        //call tokenizer
        try {
            Tokenizer tokenizer = new Tokenizer(input);
            List<Token> tokens = tokenizer.tokenize();
            System.out.println("Tokens: " + tokens); //test tokenizer
        //call parser
            Parser parser = new Parser(tokens);
            Node tree = parser.parse();
            System.out.println("Parse Successful"); //for debugging/showcase
            System.out.println("Tree:");
            printTree(tree, "", false); //calls print tree to gen and prints root `--
            System.out.println("Evaluation Result: " + tree.evaluate());
        }
        catch (Exception e) { //catches errors
            System.out.println("Error: " + e.getMessage());
        }
    }

//prints tree: node is current node, prefix is the indentation/lines being created
//isLeft controls if node is left or right child (|-- or `--)
    private static void printTree(Node node, String prefix, boolean isLeft) {
        String newPrefix; //builds tree branches base on side of child
        if (isLeft) {
            newPrefix = prefix + "|   ";
        } 
        else {
            newPrefix = prefix + "    ";
        }
        if (node instanceof Binop b) { //if binop, prints op and calls on left and right children
            if (isLeft) {
                System.out.println(prefix + "|-- " + b.getOp().getValue());
            }
            else {
                System.out.println(prefix + "`-- " + b.getOp().getValue());
            }
            printTree(b.getLeft(), newPrefix, true);
            printTree(b.getRight(), newPrefix, false);
        } 
        else if (node instanceof Unop u) { //prints - then prints operand
            if (isLeft) {
                System.out.println(prefix + "|-- (-)");
            }
            else {
                System.out.println(prefix + "`-- (-)");
            }
            printTree(u.getOperand(), newPrefix, false);
        } 
        //leafs (|-- or `--)
        else if (node instanceof NumberNode n) {
            if (isLeft) {
                System.out.println(prefix + "|-- " + n.getValue());
            }
            else {
                System.out.println(prefix + "`-- " + n.getValue());
            }
        }
    }
}