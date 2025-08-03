package parser;

/**
 * Represents a token in the parsing process, consisting of a {@code TokenType} and an optional value.
 * 
 * <p>
 * Tokens are used to represent the smallest units of meaning in the command input,
 * such as keywords, or variables.
 * </p>
 */
public class Token {
    private TokenType tokenType; //The type of the token
    private String value; //The value associated with the token

    //Constructor to create a token with a specified type and value.
    public Token(TokenType tokenType, String value) {
        this.tokenType = tokenType; //Set the token type
        this.value = value; //Set the token value
    }

    //Constructor to create a token with only a specified type
    public Token(TokenType tokenType) {
        this.tokenType = tokenType; //Set the token type
        this.value = null; //Set the token value to null
    }

    //Gets the token type of this token.
    public TokenType getTokenType() {
        return tokenType; //Return the token type
    }

    //Gets the value of this token.
    public String getValue() {
        return value; //Return the token value
    }
}