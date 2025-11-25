package com.pokedex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * Main application class for Pokedex Backend
 * Enables caching for performance optimization
 */
@SpringBootApplication
@EnableCaching
public class PokedexApplication {

    public static void main(String[] args) {
        SpringApplication.run(PokedexApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("🚀 Pokedex Backend Server Started!");
        System.out.println("📍 Server running at: http://localhost:8080");
        System.out.println("📖 API Docs: http://localhost:8080/api/v1/pokemon");
        System.out.println("========================================\n");
    }
}
