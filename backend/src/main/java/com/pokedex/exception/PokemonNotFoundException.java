package com.pokedex.exception;

/**
 * Exception thrown when Pokemon is not found
 */
public class PokemonNotFoundException extends RuntimeException {
    
    public PokemonNotFoundException(String message) {
        super(message);
    }
    
    public PokemonNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
