package com.pokedex.service;

import com.pokedex.config.CacheConfig;
import com.pokedex.exception.PokemonNotFoundException;
import com.pokedex.model.Pokemon;
import com.pokedex.model.PokemonSpecies;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

/**
 * Service to interact with PokeAPI
 * Implements caching for improved performance
 */
@Service
public class PokeApiService {
    
    private static final Logger logger = LoggerFactory.getLogger(PokeApiService.class);
    private static final String POKEAPI_BASE_URL = "https://pokeapi.co/api/v2";
    
    private final RestTemplate restTemplate;
    
    public PokeApiService() {
        this.restTemplate = new RestTemplate();
    }
    
    /**
     * Fetch Pokemon data by name or ID
     * Results are cached for performance
     */
    @Cacheable(value = CacheConfig.POKEMON_CACHE, key = "#nameOrId.toLowerCase()")
    public Pokemon getPokemon(String nameOrId) {
        try {
            String url = String.format("%s/pokemon/%s", POKEAPI_BASE_URL, nameOrId.toLowerCase());
            logger.info("Fetching Pokemon from API: {}", nameOrId);
            
            Pokemon pokemon = restTemplate.getForObject(url, Pokemon.class);
            
            if (pokemon == null) {
                throw new PokemonNotFoundException("Pokemon not found: " + nameOrId);
            }
            
            logger.info("Successfully fetched Pokemon: {}", pokemon.getName());
            return pokemon;
            
        } catch (HttpClientErrorException.NotFound e) {
            logger.warn("Pokemon not found: {}", nameOrId);
            throw new PokemonNotFoundException("Pokemon not found: " + nameOrId);
        } catch (Exception e) {
            logger.error("Error fetching Pokemon: {}", nameOrId, e);
            throw new RuntimeException("Failed to fetch Pokemon data", e);
        }
    }
    
    /**
     * Fetch Pokemon species data by ID
     * Contains additional info like description, habitat
     */
    @Cacheable(value = CacheConfig.POKEMON_SPECIES_CACHE, key = "#id")
    public PokemonSpecies getPokemonSpecies(Long id) {
        try {
            String url = String.format("%s/pokemon-species/%d", POKEAPI_BASE_URL, id);
            logger.info("Fetching Pokemon species from API: {}", id);
            
            PokemonSpecies species = restTemplate.getForObject(url, PokemonSpecies.class);
            
            logger.info("Successfully fetched Pokemon species: {}", id);
            return species;
            
        } catch (HttpClientErrorException.NotFound e) {
            logger.warn("Pokemon species not found: {}", id);
            return null;
        } catch (Exception e) {
            logger.error("Error fetching Pokemon species: {}", id, e);
            return null;
        }
    }
}
