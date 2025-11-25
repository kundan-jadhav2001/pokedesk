package com.pokedex.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

/**
 * Cache configuration using Caffeine
 * Implements cache expiry and size limits for optimal performance
 */
@Configuration
public class CacheConfig {

    public static final String POKEMON_CACHE = "pokemon";
    public static final String POKEMON_SPECIES_CACHE = "pokemonSpecies";
    
    // Cache configuration constants
    private static final int MAX_CACHE_SIZE = 500;
    private static final int CACHE_EXPIRY_HOURS = 24;

    @Bean
    public CacheManager cacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager(
            POKEMON_CACHE, 
            POKEMON_SPECIES_CACHE
        );
        cacheManager.setCaffeine(caffeineCacheBuilder());
        return cacheManager;
    }

    private Caffeine<Object, Object> caffeineCacheBuilder() {
        return Caffeine.newBuilder()
                .maximumSize(MAX_CACHE_SIZE)
                .expireAfterWrite(CACHE_EXPIRY_HOURS, TimeUnit.HOURS)
                .recordStats(); // Enable stats for monitoring
    }
}
