package com.pokedex.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * Pokemon data model
 * Maps to PokeAPI response structure
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Pokemon {
    
    private Long id;
    private String name;
    private Integer height;
    private Integer weight;
    
    @JsonProperty("base_experience")
    private Integer baseExperience;
    
    private List<TypeSlot> types;
    private List<AbilitySlot> abilities;
    private List<StatSlot> stats;
    private Sprites sprites;
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TypeSlot {
        private Integer slot;
        private Type type;
        
        @Data
        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Type {
            private String name;
            private String url;
        }
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AbilitySlot {
        private Integer slot;
        private Ability ability;
        
        @JsonProperty("is_hidden")
        private Boolean isHidden;
        
        @Data
        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Ability {
            private String name;
            private String url;
        }
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class StatSlot {
        @JsonProperty("base_stat")
        private Integer baseStat;
        
        private Integer effort;
        private Stat stat;
        
        @Data
        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Stat {
            private String name;
            private String url;
        }
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Sprites {
        @JsonProperty("front_default")
        private String frontDefault;
        
        @JsonProperty("front_shiny")
        private String frontShiny;
        
        @JsonProperty("back_default")
        private String backDefault;
        
        @JsonProperty("back_shiny")
        private String backShiny;
        
        private Other other;
        
        @Data
        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Other {
            @JsonProperty("official-artwork")
            private OfficialArtwork officialArtwork;
            
            @Data
            @JsonIgnoreProperties(ignoreUnknown = true)
            public static class OfficialArtwork {
                @JsonProperty("front_default")
                private String frontDefault;
                
                @JsonProperty("front_shiny")
                private String frontShiny;
            }
        }
    }
}
