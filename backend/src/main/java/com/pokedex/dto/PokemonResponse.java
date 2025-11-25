package com.pokedex.dto;

import com.pokedex.model.Pokemon;
import com.pokedex.model.PokemonSpecies;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Combined response DTO for Pokemon information
 * Merges data from Pokemon and PokemonSpecies endpoints
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PokemonResponse {
    
    private Long id;
    private String name;
    private Integer height;
    private Integer weight;
    private Integer baseExperience;
    private String description;
    private String habitat;
    private String generation;
    private Boolean isLegendary;
    private Boolean isMythical;
    private Integer captureRate;
    
    private Pokemon.Sprites sprites;
    private java.util.List<Pokemon.TypeSlot> types;
    private java.util.List<Pokemon.AbilitySlot> abilities;
    private java.util.List<Pokemon.StatSlot> stats;
    
    private Boolean fromCache;
    
    /**
     * Factory method to create response from Pokemon and Species data
     */
    public static PokemonResponse from(Pokemon pokemon, PokemonSpecies species, boolean fromCache) {
        String description = null;
        if (species != null && species.getFlavorTextEntries() != null) {
            description = species.getFlavorTextEntries().stream()
                    .filter(entry -> "en".equals(entry.getLanguage().getName()))
                    .map(PokemonSpecies.FlavorTextEntry::getFlavorText)
                    .findFirst()
                    .orElse(null);
            
            if (description != null) {
                description = description.replaceAll("\\n|\\f", " ").trim();
            }
        }
        
        return PokemonResponse.builder()
                .id(pokemon.getId())
                .name(pokemon.getName())
                .height(pokemon.getHeight())
                .weight(pokemon.getWeight())
                .baseExperience(pokemon.getBaseExperience())
                .description(description)
                .habitat(species != null && species.getHabitat() != null ? 
                        species.getHabitat().getName() : null)
                .generation(species != null && species.getGeneration() != null ? 
                        species.getGeneration().getName() : null)
                .isLegendary(species != null ? species.getIsLegendary() : false)
                .isMythical(species != null ? species.getIsMythical() : false)
                .captureRate(species != null ? species.getCaptureRate() : null)
                .sprites(pokemon.getSprites())
                .types(pokemon.getTypes())
                .abilities(pokemon.getAbilities())
                .stats(pokemon.getStats())
                .fromCache(fromCache)
                .build();
    }
}
