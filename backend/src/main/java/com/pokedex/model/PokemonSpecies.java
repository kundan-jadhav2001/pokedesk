package com.pokedex.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * Pokemon Species data model
 * Contains additional information like description, habitat, etc.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PokemonSpecies {
    
    private Long id;
    private String name;
    
    @JsonProperty("flavor_text_entries")
    private List<FlavorTextEntry> flavorTextEntries;
    
    private Habitat habitat;
    
    @JsonProperty("generation")
    private Generation generation;
    
    @JsonProperty("is_legendary")
    private Boolean isLegendary;
    
    @JsonProperty("is_mythical")
    private Boolean isMythical;
    
    @JsonProperty("capture_rate")
    private Integer captureRate;
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class FlavorTextEntry {
        @JsonProperty("flavor_text")
        private String flavorText;
        
        private Language language;
        
        @Data
        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Language {
            private String name;
        }
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Habitat {
        private String name;
        private String url;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Generation {
        private String name;
        private String url;
    }
}
