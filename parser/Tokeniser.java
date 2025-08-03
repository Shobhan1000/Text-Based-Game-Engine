package parser;

import java.util.ArrayList;

/**
 * The {@code Tokeniser} class is responsible for converting a string input into a list of tokens
 * that can be parsed into commands by the game.
 * 
 * <p>
 * The tokeniser identifies keywords, variables, and special symbols, assigning each a {@code TokenType}.
 * </p>
 */
public class Tokeniser {
    //List to store tokens after tokenization
    private ArrayList<Token> tokens;

    //Array of keywords that are recognized in the tokenization process
    private static final String[] keywords = {"use", "get", "drop", "look", "status", "help", "quit", "error", "var", "move", "preposition", "on", "combine", "uncombine", "fight", "eol"};

    //Corresponding TokenTypes for each keyword
    private static final TokenType[] keywordsType = {TokenType.USE, TokenType.GET, TokenType.DROP, TokenType.LOOK, TokenType.STATUS, TokenType.HELP, TokenType.QUIT, TokenType.ERROR, TokenType.VAR, TokenType.MOVE, TokenType.PREPOSITION, TokenType.PREPOSITION, TokenType.COMBINE, TokenType.UNCOMBINE, TokenType.FIGHT, TokenType.EOL};

    //Constructor to initialize the Tokeniser with an empty token list
    public Tokeniser() {
        this.tokens = new ArrayList<>();
    }

    //Getter method to retrieve the list of tokens
    public ArrayList<Token> getTokens() {
        return tokens;
    }

    //Sanitizes the input string by trimming and converting to lowercase.
    public String sanitise(String s) {
        //Return an empty string if input is null or empty
        if (s == null || s.isEmpty()) {
            return "";
        }
        //Trim and convert the string to lowercase
        return s.trim().toLowerCase();
    }

    //Tokenizes the input string by splitting it into words and categorizing them as either keywords or variables.
    public void tokenise(String s) {
        String sanitised = sanitise(s); //Sanitize the input string
        String[] parts = sanitised.split("\\s+"); //Split the sanitized string into parts based on whitespace
        tokens.clear(); //Clear any previous tokens

        //Iterate through each part and check if it matches a keyword
        for (String part : parts) {
            boolean isKeyword = false;

            //Check if the part matches any keyword
            for (int i = 0; i < keywords.length; i++) {
                if (keywords[i].equals(part)) {
                    //If it's a keyword, create a token with the corresponding TokenType
                    tokens.add(new Token(keywordsType[i], part));
                    isKeyword = true;
                    break;
                }
            }

            //If the part is not a keyword, create a token with TokenType.VAR
            if (isKeyword == false) {
                tokens.add(new Token(TokenType.VAR, part));
            }
        }

        //Add an "end of line" (EOL) token at the end
        tokens.add(new Token(TokenType.EOL, "eol"));
    }
}