package Lexer;

import java.util.HashMap;

public class Token {
    private  TokenType type;
    private String value;

    Token(TokenType type, String value){
        this.type = type;
        this.value = value;
    }



    public static Token create(String symbol){
        return new Token(TokenType.identify_token_type(symbol),symbol);
    }
    public static Token create(char symbol){
        return Token.create(Character.toString(symbol));
    }

    @Override
    public boolean equals(Object obj) {
        if(!(obj instanceof Token)) throw new IllegalArgumentException("This need to be a Lexer.Token object");
        Token token = (Token) obj;
        return this.type == token.type && this.value.equals(token.value);
    }
    @Override
    public String toString() {
        return this.type+"("+this.value+")";
    }
}


