package Test;

import Lexer.*;
import org.junit.jupiter.api.Assertions;

import java.util.List;

class LexerTest {

    @org.junit.jupiter.api.Test
    void tokenization() {
        String math = "5+5";
        String mult = "88*69+9";
        String bizar = "cinco+69";
        Lexer lexer = new Lexer();
        Assertions.assertEquals(lexer.tokenization(math), List.of(Token.create("5"), Token.create("+"), Token.create("5")));
        Assertions.assertEquals(lexer.tokenization(mult),
                List.of(Token.create("88"),
                        Token.create("*"),
                        Token.create("69"),
                        Token.create("+"),
                        Token.create("9")));
        Assertions.assertEquals(lexer.tokenization(bizar),
                List.of(Token.create("cinco"),
                        Token.create("+"),
                        Token.create("69")));
    }
}