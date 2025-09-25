package Lexer;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Lexer {
    private LexerStates lexer_state = LexerStates.STOPED;
    private final StringBuilder holder = new StringBuilder();

    public Lexer() {
    }


    public List<Token> tokenization(String code_line) {
        ArrayList<Token> tokens_list = new ArrayList<>();
        Pattern space_cutter_pattern = Pattern.compile("\\S+");
        Matcher matcher = space_cutter_pattern.matcher(code_line);
        while (matcher.find()) {
            for (char symbol : matcher.group().trim().toCharArray()) {
                change_state(symbol, tokens_list);
                register_symbols(symbol);
            }
            //reset implementation
            save_token(tokens_list, lexer_state);
            lexer_state = LexerStates.STOPED;

        }
        return tokens_list;
    }

    private void change_state(char symbol, ArrayList<Token> tokens_list) {
        // if can change his state, the code returns true
        LexerStates old_state = lexer_state;
        if (isOperation(symbol)) lexer_state = LexerStates.MATH_OPERATIONS;
        if (Character.isDigit(symbol)) this.lexer_state = LexerStates.NUMBERS;
        if (Character.isAlphabetic(symbol)) this.lexer_state = LexerStates.TEXT;
        if (old_state != lexer_state) save_token(tokens_list, old_state);
    }

    private void register_symbols(char symbol) {
        holder.append(symbol);
    }

    private boolean isOperation(char symbol) {
        String operation = Character.toString(symbol);
        return operation.equals("+") || operation.equals("-") || operation.equals("*") || operation.equals("/");
    }

    private void save_token(List<Token> token_list, LexerStates state) {
        if (state == LexerStates.STOPED) return;
        token_list.add(Token.create(holder.toString()));
        holder.delete(0, holder.length());
    }
}

enum LexerStates {
    STOPED,
    NUMBERS,
    MATH_OPERATIONS,
    TEXT,
}
