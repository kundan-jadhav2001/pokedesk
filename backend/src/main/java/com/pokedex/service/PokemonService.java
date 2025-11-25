package com.pokedex.service;

import com.pokedex.dto.PokemonResponse;
import com.pokedex.model.Pokemon;
import com.pokedex.model.PokemonSpecies;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

/**
 * Business logic service for Pokemon operations
 * Orchestrates data fetching and caching
 */
@Service
public class PokemonService {
    
    private static final Logger logger = LoggerFactory.getLogger(PokemonService.class);
    
    private final PokeApiService pokeApiService;
    private final CacheManager cacheManager;
    
    @Autowired
    public PokemonService(PokeApiService pokeApiService, CacheManager cacheManager) {
        this.pokeApiService = pokeApiService;
        this.cacheManager = cacheManager;
    }
    
    /**
     * Search for Pokemon by name or ID
     * Combines data from multiple API endpoints
     */
    public PokemonResponse searchPokemon(String nameOrId) {
        logger.info("Searching for Pokemon: {}", nameOrId);
        
        // Check if data is in cache
        boolean fromCache = isInCache(nameOrId);
        
        // Fetch Pokemon basic data
        Pokemon pokemon = pokeApiService.getPokemon(nameOrId);
        
        // Fetch additional species data
        PokemonSpecies species = null;
        if (pokemon.getId() != null) {
            species = pokeApiService.getPokemonSpecies(pokemon.getId());
        }
        
        // Build combined response
        PokemonResponse response = PokemonResponse.from(pokemon, species, fromCache);
        
        logger.info("Successfully retrieved Pokemon: {} (from cache: {})", 
                   pokemon.getName(), fromCache);
        
        return response;
    }
    
    /**
     * Check if Pokemon is in cache
     */
    private boolean isInCache(String nameOrId) {
        Cache cache = cacheManager.getCache("pokemon");
        return cache != null && cache.get(nameOrId.toLowerCase()) != null;
    }
    
    /**
     * Get cache statistics
     */
    public String getCacheStats() {
        Cache pokemonCache = cacheManager.getCache("pokemon");
        Cache speciesCache = cacheManager.getCache("pokemonSpecies");
        
        StringBuilder stats = new StringBuilder();
        stats.append("Cache Statistics:\n");
        stats.append("Pokemon Cache: ").append(pokemonCache != null ? "Active" : "Inactive").append("\n");
        stats.append("Species Cache: ").append(speciesCache != null ? "Active" : "Inactive").append("\n");
        
        return stats.toString();
    }
}
