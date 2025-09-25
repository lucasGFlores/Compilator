package Sintax;

public enum Operations{
    ADD,
    SUB,
    TIMES,
    DIV;
    static public Operations convert(String op){
        return switch (op) {
            case "+" -> ADD;
            case "-" -> SUB;
            case "*" -> TIMES;
            case "/" -> DIV;
            default -> throw new IllegalArgumentException("need to be a operator");
        };
    }
}
