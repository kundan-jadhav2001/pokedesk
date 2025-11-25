package com.pokedex.controller;

import com.pokedex.dto.PokemonResponse;
import com.pokedex.service.PokemonService;
import jakarta.validation.constraints.NotBlank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for Pokemon operations
 * Follows RESTful API guidelines
 */
@RestController
@RequestMapping("/api/v1/pokemon")
@Validated
@CrossOrigin(origins = "*")
public class PokemonController {
    
    private static final Logger logger = LoggerFactory.getLogger(PokemonController.class);
    
    private final PokemonService pokemonService;
    
    @Autowired
    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }
    
    /**
     * GET /api/v1/pokemon/{nameOrId}
     * Search for Pokemon by name or ID
     * 
     * @param nameOrId Pokemon name or numeric ID
     * @return Pokemon details with rich information
     */
    @GetMapping("/{nameOrId}")
    public ResponseEntity<PokemonResponse> getPokemon(
            @PathVariable @NotBlank String nameOrId) {
        
        logger.info("Received request to search Pokemon: {}", nameOrId);
        
        PokemonResponse response = pokemonService.searchPokemon(nameOrId);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * GET /api/v1/pokemon/cache/stats
     * Get cache statistics
     */
    @GetMapping("/cache/stats")
    public ResponseEntity<String> getCacheStats() {
        logger.info("Received request for cache statistics");
        String stats = pokemonService.getCacheStats();
        return ResponseEntity.ok(stats);
    }
    
    /**
     * GET /api/v1/pokemon
     * Health check endpoint
     */
    @GetMapping
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Pokedex API is running! Use /api/v1/pokemon/{name} to search.");
    }
}
