package Sintax;

// Expressões
public class Num extends ExprNode {
    int value;

    public Num(int v) {
        this.value = v;
    }

    @Override
    public boolean equals(Object obj) {
        if( !(obj instanceof Num)) return false;
        return value == ((Num)obj).value;
    }

    @Override
    public String toString() {
        return "Num(" + value +
                ')';
    }
}
