package Sintax;

import Lexer.Token;
import Lexer.TokenType;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Stack;

public class ArithmeticSintaxer {
    //This solution uses the ideias of ShuntingYard from Dijkstra, where use two stacks to organize numbers and operators to realize the arithmetic
    final private Stack<ExprNode> numbers_stack = new Stack<>();
    final private Stack<String> operators_stack = new Stack<>();
    private boolean get_next_num = false;

    public ArithmeticSintaxer() {
    }

    private void reset() {
        numbers_stack.removeAllElements();
        operators_stack.removeAllElements();
        get_next_num = false;
    }

    public BinOp construct(List<Token> arithmetic_tokens) {
        reset();
        for (Token token : arithmetic_tokens) {
            if (token.type != TokenType.NUM && token.type != TokenType.OPERATION && token.type != TokenType.VAR)
                throw new IllegalArgumentException("just arithmetic tokens");

            if (token.type == TokenType.NUM) {
                if (get_next_num) {
                     numbers_stack.add(
                             consume(
                                     operators_stack.removeLast(),
                                     numbers_stack.removeLast(),
                                     new Num(Integer.parseInt(token.value))));
                    get_next_num = false;
                    continue;
                }
                numbers_stack.add(new Num(Integer.parseInt(token.value)));
            }
            if (token.type == TokenType.VAR) numbers_stack.add(new Var(token.value));
            if (token.type == TokenType.OPERATION) {
                try {
                    switch (ArithmeticPriority.priorityBetween(operators_stack.getLast(),token.value)) {
                        case HIGHER ->
                                numbers_stack.add(consume(operators_stack.removeLast(), numbers_stack.removeLast(), numbers_stack.removeLast()));
                        case LOWER -> get_next_num = true;
                    }
                    operators_stack.add(token.value);

                } catch (NoSuchElementException e){
                    operators_stack.add(token.value);

                }
            }
        }
        while (!operators_stack.empty()){
            numbers_stack.add(
                    consume(
                            operators_stack.removeLast(),
                            numbers_stack.removeLast(),
                            numbers_stack.removeLast()
                            )
            );
        }

            return (BinOp) numbers_stack.getLast();

    }

    private BinOp consume(String operation, ExprNode num1, ExprNode num2) {
        return new BinOp(Operations.convert(operation), num1, num2);
    }

}
 enum ArithmeticPriority {
    Addition_Subtraction,
    Multiplication_division,
    Exponentiation_logarithm;

    enum PriorityLever{
        LOWER,
        EQUAL,
        HIGHER
    }

    static public PriorityLever priorityBetween(String operation1, String operation2) {
        int comparative = sync_operation(operation1).compareTo(sync_operation(operation2));
        if (comparative < 0) return PriorityLever.LOWER;
        if(comparative == 0) return PriorityLever.EQUAL;
        return PriorityLever.HIGHER;
    }
    static public boolean is_more_priori(String operation1, String operation2) {
        return sync_operation(operation1).compareTo(sync_operation(operation2)) > 0;
    }

    private static ArithmeticPriority sync_operation(String operation) {
        return switch (operation) {
            case "+", "-" -> Addition_Subtraction;
            case "*", "/" -> Multiplication_division;
            case "^", "log" -> Exponentiation_logarithm;
            default -> throw new IllegalStateException("Unexpected value: " + operation);
        };
    }
}

