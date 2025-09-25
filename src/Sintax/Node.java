package Sintax;

public abstract class Node {}

abstract class ExprNode extends Node {}
abstract class InstructionNode extends Node {}


class Var extends ExprNode {
    String name;
    Var(String n) { this.name = n; }
}
class Comparation extends ExprNode{}


// Instruções
class Assign extends InstructionNode {
    Var var;
    ExprNode expr;
    Assign(Var v, ExprNode e) { this.var = v; this.expr = e; }
}

class IfNode extends InstructionNode {
    ExprNode condition;
    InstructionNode body;
    IfNode(ExprNode c, InstructionNode b) { this.condition = c; this.body = b; }
}