package Sintax;

public class BinOp extends ExprNode {
    Operations op;
    ExprNode left, right;
    public BinOp(Operations op, ExprNode l, ExprNode r) {
        this.op = op; this.left = l; this.right = r;
    }

    @Override
    public String toString() {
        return "BinOp("+left+" "+op+" "+right+")";
    }

    @Override
    public boolean equals(Object obj) {
        if( !(obj instanceof BinOp)) return false;
        return left.equals(((BinOp) obj).left)&& right.equals(((BinOp) obj).right) && op.equals(((BinOp) obj).op);
    }
}
