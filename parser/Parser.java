package parser;
import commands.*;

import java.util.ArrayList;

/**
 * The {@code Parser} class processes a list of tokens and converts them into {@code Command} objects
 * that can be executed by the game.
 * 
 * <p>
 * The parser identifies the type of command from the tokens and creates the appropriate command object.
 * If the command is invalid or incomplete, a {@code CommandErrorException} is thrown.
 * </p>
 */
public class Parser {
    //Default constructor for Parser class
    public Parser() {}

    /**
     * Parses a list of tokens and converts them into a {@code Command} object.
     * 
     * @param tokens the list of tokens to parse
     * @return the corresponding {@code Command} object
     * @throws CommandErrorException if the command is invalid or incomplete
     */
    public Command parse(ArrayList<Token> tokens) throws CommandErrorException {
        //Check if the token list is empty, which indicates invalid input
        if (tokens.isEmpty()) {
            throw new CommandErrorException("\nInvalid input\n");
        }

        //Get the first token in the list
        Token token = tokens.get(0);

        //Check if the token type is one of the valid commands
        if (token.getTokenType() != TokenType.USE && token.getTokenType() != TokenType.GET && token.getTokenType() != TokenType.DROP && token.getTokenType() != TokenType.LOOK && token.getTokenType() != TokenType.STATUS && token.getTokenType() != TokenType.HELP && token.getTokenType() != TokenType.QUIT && token.getTokenType() != TokenType.ERROR && token.getTokenType() != TokenType.VAR && token.getTokenType() != TokenType.MOVE && token.getTokenType() != TokenType.PREPOSITION && token.getTokenType() != TokenType.EOL) {
            //If the token is invalid or contains null value, throw an error
            if (token == null || token.getValue() == null) {
                throw new CommandErrorException("\nInvalid input\n");
            }
        }

        //Process the command based on the token type
        switch (token.getTokenType()) {
            case MOVE:
                //Check if there are sufficient tokens for a valid move command
                if (tokens.size() < 2) {
                    throw new CommandErrorException("\nInvalid move input\n");
                } else {
                    //Create a Move command using the second token's value
                    return new Move(tokens.get(1).getValue());
                }
            case USE:
                //Check if there are enough tokens for a valid use command
                if (tokens.size() < 3) {
                    throw new CommandErrorException("\nInvalid use input\n");
                } else if (tokens.size() == 7) {
                    //Handle the case where there are 7 tokens for a specific use case
                    return new Use(tokens.get(1).getValue(), tokens.get(4).getValue());
                } else {
                    //Handle the general case for use command
                    return new Use(tokens.get(1).getValue(), tokens.get(3).getValue());
                }
            case GET:
                //Check if there are enough tokens for a valid get command
                if (tokens.size() < 2) {
                    throw new CommandErrorException("\nInvalid get input\n");
                }
                //Create a Get command using the second token's value
                return new Get(tokens.get(1).getValue());
            case DROP:
                //Check if there are enough tokens for a valid drop command
                if (tokens.size() < 2) {
                    throw new CommandErrorException("\nInvalid drop input\n");
                }
                //Create a Drop command using the second token's value
                return new Drop(tokens.get(1).getValue());
            case LOOK:
                //Check if there are enough tokens for a valid look command
                if (tokens.size() < 2) {
                    throw new CommandErrorException("\nInvalid look input\n");
                }
                //Create a Look command using the second token's value
                return new Look(tokens.get(1).getValue());
            case STATUS:
                //Check if there are enough tokens for a valid status command
                if (tokens.size() < 2) {
                    throw new CommandErrorException("\nInvalid status input\n");
                }
                //Create a Status command using the second token's value
                return new Status(tokens.get(1).getValue());
            case HELP:
                //Check if the help command has more than one token
                if (tokens.size() > 1) {
                    //Create a Help command using the second token's value
                    return new Help(tokens.get(1).getValue());
                } else {
                    //Create a Help command with an empty string
                    return new Help("");
                }
            case COMBINE:
                //Check if there are enough tokens for a valid combine command
                if (tokens.size() < 4) {
                    throw new CommandErrorException("\nInvalid combine input\n");
                }
                //Create a Combine command using the appropriate tokens
                return new Combine(tokens.get(1).getValue(), tokens.get(3).getValue());
            case UNCOMBINE:
                //Create an Uncombine command
                return new Uncombine();
            case FIGHT:
                //Check if there are enough tokens for a valid fight command
                if (tokens.size() < 2) {
                    throw new CommandErrorException("\nInvalid fight input\n");
                } else {
                    //Create a Fight command using the second token's value
                    return new Fight(tokens.get(1).getValue());
                }
            case QUIT:
                //Create a Quit command
                return new Quit();
            default:
                //Throw an error if the token type doesn't match any valid commands
                throw new CommandErrorException("\nInvalid input\n");
        }
    }
}