package Lexer;

import java.util.HashMap;

public enum TokenType {
    VAR,
    NUM,
    OPERATION,
    Error;

    // create a Hash map to hold all the tokens of language, getting the quantity of options in Lexer.TokenType enum
    final private static HashMap<String,TokenType> tokensMap = create_token_hash();
    private static HashMap<String,TokenType> create_token_hash() {
        HashMap<String,TokenType> token_map = new HashMap<>(TokenType.values().length);
        token_map.put("-",OPERATION);
        token_map.put("+",OPERATION);
        token_map.put("*", OPERATION);
        token_map.put("/",OPERATION);
        return token_map;
    }
    public static TokenType identify_token_type(String symbol){
        if (tokensMap.containsKey(symbol)) return tokensMap.get(symbol);
        if (symbol.chars().allMatch(Character::isDigit)) return NUM;
        if (symbol.chars().allMatch(Character::isAlphabetic)) return VAR;
        return Error;
    }

}
